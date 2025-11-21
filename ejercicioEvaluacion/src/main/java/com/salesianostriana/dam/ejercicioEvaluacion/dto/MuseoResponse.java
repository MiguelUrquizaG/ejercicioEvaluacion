package com.salesianostriana.dam.ejercicioEvaluacion.dto;

import com.salesianostriana.dam.ejercicioEvaluacion.model.Museo;

public record MuseoResponse(
        Long id,
        String nombre,
        String ciudad,
        String anyo,
        int numSalas,
        String descripcion,
        String url,
        String urlImagen
) {

    public static MuseoResponse of(Museo museo){

        return new MuseoResponse(
                museo.getId(),
                museo.getNombre(),
                museo.getCiudad(),
                museo.getAnyo(),
                museo.getNumSalas(),
                museo.getDescripcion(),
                museo.getUrl(),
                museo.getUrlImagen()
        );
    }
}
