package com.estudos.api.pokedex.client;


import com.estudos.api.pokedex.dto.PokemonApiResponse;
import com.estudos.api.pokedex.dto.PokemonResponseDTO;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class PokeApiClient { //Faz requisições HTTP (get)
                             //Recebe e converte Json em objeto Java

    private final WebClient webClient;

    public PokeApiClient(WebClient webClient) {
        this.webClient = webClient;
    }




    public PokemonApiResponse buscarPokemon(String nomeOuId) {
        return webClient
                .get()
                .uri("/pokemon/{nomeOuId}", nomeOuId)
                .retrieve()
                .bodyToMono(PokemonApiResponse.class)
                .block();
    }

    public PokemonResponseDTO buscarPokemonFormatado(String nomeOuId){
        PokemonApiResponse apiResponse = buscarPokemon(nomeOuId);

        return new PokemonResponseDTO(
                Math.toIntExact(apiResponse.getId()),
                apiResponse.getName(),
                apiResponse.getTypes()
                        .stream()
                        .map(t -> t.getType().getName())
                        .toList()
        );
    }
}
