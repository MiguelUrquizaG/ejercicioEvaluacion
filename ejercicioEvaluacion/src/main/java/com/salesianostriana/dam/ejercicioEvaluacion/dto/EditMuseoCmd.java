package com.salesianostriana.dam.ejercicioEvaluacion.dto;

import com.salesianostriana.dam.ejercicioEvaluacion.model.Museo;

public record EditMuseoCmd(
         String nombre,
        String ciudad,
         String anyo,
         int numSalas,
         String descripcion,
         String url,
         String urlImagen
) {

    public static Museo toEntity(EditMuseoCmd cmd){
        return  new Museo().builder()
                .nombre(cmd.nombre())
                .ciudad(cmd.ciudad())
                .anyo(cmd.anyo())
                .numSalas(cmd.numSalas)
                .descripcion(cmd.descripcion)
                .url(cmd.url())
                .urlImagen(cmd.urlImagen)
                .build();
    }
}
