package com.estudos.api.pokedex.repository;

import com.estudos.api.pokedex.dto.PokemonResponseDTO;
import com.estudos.api.pokedex.model.Pokemon;
import com.estudos.api.pokedex.model.Tipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PokemonRepository extends JpaRepository<Pokemon, Long> {


    List<Pokemon> findPokemonByOrderByPokeApiId();
    Optional<Pokemon> findByNomeIgnoreCaseOrPokeApiId(String nome, Integer pokeApiId);




    @Query("""
        SELECT DISTINCT p
        FROM Pokemon p
        JOIN p.tipos t
        WHERE LOWER(t.nome) = LOWER(:nomeTipo)
        ORDER BY p.pokeApiId ASC
    """)
    List<Pokemon> buscarPorTipo(@Param("nomeTipo") String nomeTipo);

    Optional<Pokemon> findByPokeApiId(int pokeApiId);

    Optional<Pokemon> findByNomeIgnoreCase(String nomeOuId);
}
