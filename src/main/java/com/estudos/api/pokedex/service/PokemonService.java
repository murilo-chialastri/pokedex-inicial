package com.estudos.api.pokedex.service;

import com.estudos.api.pokedex.client.PokeApiClient;
import com.estudos.api.pokedex.dto.PokemonApiResponse;
import com.estudos.api.pokedex.dto.PokemonResponseDTO;
import com.estudos.api.pokedex.model.Pokemon;
import com.estudos.api.pokedex.model.Tipo;
import com.estudos.api.pokedex.repository.PokemonRepository;
import com.estudos.api.pokedex.repository.TipoRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PokemonService {

    private final PokeApiClient pokeApiClient;
    private final PokemonRepository pokemonRepository;
    private final TipoRepository tipoRepository;

    public PokemonService(PokeApiClient pokeApiClient,
                          PokemonRepository pokemonRepository, TipoRepository tipoRepository) {
        this.pokeApiClient = pokeApiClient;
        this.pokemonRepository = pokemonRepository;
        this.tipoRepository = tipoRepository;
    }

    public PokemonResponseDTO converterParaDTO (Pokemon pokemons){
        List<String> tipos = pokemons.getTipos()
                .stream()
                .map(Tipo::getNome)
                .toList();

        return new PokemonResponseDTO(
                pokemons.getPokeApiId(),
                pokemons.getNome(),
                tipos);
    }

    public List<PokemonResponseDTO> converterListaParaDTO (List<Pokemon> pokemons){
        return pokemons.stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public Integer converterParaInt (String nomeOuId) {
        try {
            return Integer.parseInt(nomeOuId);
        } catch (NumberFormatException ex){
            return null;
        }
    }

    public PokemonResponseDTO buscaOuSalva(String nomeOuId){
        Optional<Pokemon> existe =
                nomeOuId.matches("\\d+")
                        ? pokemonRepository.findByPokeApiId(Integer.parseInt(nomeOuId))// o "?" é igual a um if e ":" seria um else
                        : pokemonRepository.findByNomeIgnoreCase(nomeOuId);

        if (existe.isPresent()){
            return converterParaDTO(existe.get());
        }
        return buscarESalvar(nomeOuId);
    }

    public PokemonResponseDTO buscarESalvar(String nomeOuId) {
        PokemonApiResponse api = pokeApiClient.buscarPokemon(nomeOuId);

        Pokemon pokemon = new Pokemon();
        pokemon.setPokeApiId(Math.toIntExact(api.getId()));
        pokemon.setNome(api.getName());

        List<Tipo> tipos = api.getTypes().stream()
                .map(t -> {
                    String nomeTipo = t.getType().getName();

                    return tipoRepository.findByNomeIgnoreCase(nomeTipo)
                            .orElseGet(() ->
                                    tipoRepository.save(new Tipo(nomeTipo))
                            );
                })
                .toList();
        pokemon.setTipos(tipos);

        return converterParaDTO(pokemonRepository.save(pokemon));
    }

    public List<PokemonResponseDTO> obterTodosPokemon() {
        return converterListaParaDTO(pokemonRepository.findPokemonByOrderByPokeApiId());
        //return converterParaDTO(pokemonRepository.findAll());
    }

    public List<PokemonResponseDTO> buscarPorTipagem(String tipo) {
        return converterListaParaDTO(pokemonRepository.buscarPorTipo(tipo));
    }

}
