package com.estudos.api.pokedex.dto;

import java.lang.reflect.Type;
import java.util.List;

public class PokemonApiResponse {
    //Recebe o Json
    private Long id;
    private String name;
    private List<TypeSlot> types;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<TypeSlot> getTypes() {
        return types;
    }

    public static class TypeSlot {
        private Type type;
        public Type getType(){
            return type;
        }
    }

    public static class Type{
        private String name;
        public String getName(){
            return name;
        }
    }
}
