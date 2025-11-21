package com.salesianostriana.dam.ejercicioEvaluacion.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Museo {

    @Id
    @GeneratedValue
    private Long id;

    private String nombre;
    private String ciudad;
    private String anyo;
    private int numSalas;
    private String descripcion;
    private String url;
    private String urlImagen;
}
