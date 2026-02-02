package com.estudos.api.pokedex.repository;

import com.estudos.api.pokedex.model.Tipo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TipoRepository extends JpaRepository <Tipo, Long>{

    Optional<Tipo> findByNomeIgnoreCase(String nome);
}
