package com.salesianostriana.dam.ejercicioEvaluacion.controller;

import com.salesianostriana.dam.ejercicioEvaluacion.dto.EditMuseoCmd;
import com.salesianostriana.dam.ejercicioEvaluacion.dto.MuseoResponse;
import com.salesianostriana.dam.ejercicioEvaluacion.errors.MuseoNotFoundException;
import com.salesianostriana.dam.ejercicioEvaluacion.model.Museo;
import com.salesianostriana.dam.ejercicioEvaluacion.services.MuseoService;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/museum")
@RequiredArgsConstructor
@Tag(name = "MuseoController", description = "Es el apartado que gestiona todos los endpoints")
public class MuseoController {

    private final MuseoService museoService;

@ApiResponses({
        @ApiResponse( responseCode = "200", content = @Content(schema = @Schema(), mediaType = "application/json")),
        @ApiResponse( responseCode = "404", content = @Content(mediaType = "application/json"))
})
   @GetMapping("")
    public List<MuseoResponse> getAll(){
       List<Museo> lista = museoService.getAll();
       if (lista.isEmpty()){
           throw new MuseoNotFoundException();
       }
       return lista.stream().map(MuseoResponse::of).toList();
   }

    @GetMapping("/{id}")
    public MuseoResponse getById(@PathVariable Long id){
       return MuseoResponse.of(museoService.getById(id));
    }


    @PostMapping("")
    public ResponseEntity<MuseoResponse> create(EditMuseoCmd cmd){
        Museo m= EditMuseoCmd.toEntity(cmd);
       museoService.save(m);

       return ResponseEntity.ok().body(MuseoResponse.of(m));
   }


}
