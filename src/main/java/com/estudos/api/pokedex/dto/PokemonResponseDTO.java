package com.estudos.api.pokedex.dto;

import java.util.List;

public class PokemonResponseDTO {
//Define o formato da resposta da API

    private int numero;
    private String nome;
    private List<String> tipos;

    public PokemonResponseDTO(int numero, String nome, List<String> tipos) {
        this.numero = numero;
        this.nome = nome;
        this.tipos = tipos;
    }

    public PokemonResponseDTO(Long id) {
    }

    public int getNumero() {
        return numero;
    }

    public String getNome() {
        return nome;
    }

    public List<String> getTipos() {
        return tipos;
    }


}
