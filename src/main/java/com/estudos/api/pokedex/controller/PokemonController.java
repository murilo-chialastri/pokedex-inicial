package com.estudos.api.pokedex.controller;

import com.estudos.api.pokedex.client.PokeApiClient;
import com.estudos.api.pokedex.dto.PokemonApiResponse;
import com.estudos.api.pokedex.dto.PokemonResponseDTO;
import com.estudos.api.pokedex.model.Pokemon;
import com.estudos.api.pokedex.model.Tipo;
import com.estudos.api.pokedex.repository.PokemonRepository;
import com.estudos.api.pokedex.service.PokemonService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;

@RestController
@RequestMapping("/pokemon")
public class PokemonController {
    //Porta de entrada HTTP

    private final PokemonService pokemonService;


    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }


    @GetMapping("/{nomeOuId}")
    public PokemonResponseDTO buscarPokemon(@PathVariable String nomeOuId) {
        return pokemonService.buscaOuSalva(nomeOuId);
    }

    @GetMapping("/salvos")
    public List<PokemonResponseDTO> buscarTodos() {
        return pokemonService.obterTodosPokemon();
    }

    @GetMapping("/salvos/{tipo}")
    public List<PokemonResponseDTO> buscarPorTipo(@PathVariable String tipo) {
        return pokemonService.buscarPorTipagem(tipo);
    }


}
