package com.salesianostriana.dam.ejercicioEvaluacion.errors;

public class MuseoNotFoundException extends RuntimeException {
    public MuseoNotFoundException(String message) {
        super(message);
    }

    public MuseoNotFoundException(){
        super("No se han encontrado museos.");
    }

    public MuseoNotFoundException(Long id){
        super("No se ha encontrado el museo con el id: %d".formatted(id));
    }
}
