package com.salesianostriana.dam.ejercicioEvaluacion.errors;

import org.hibernate.tool.schema.internal.ExceptionHandlerCollectingImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler extends ExceptionHandlerCollectingImpl {

    public ProblemDetail museoNotFound(MuseoNotFoundException ex){
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());

        problemDetail.setTitle("Museos no encontrados");
        return problemDetail;
    }

    public ProblemDetail invalidMuseoData(InvalidMuseoDataException ex){
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,ex.getMessage());
        problemDetail.setTitle("Datos inválidos");

        return problemDetail;

    }

}
