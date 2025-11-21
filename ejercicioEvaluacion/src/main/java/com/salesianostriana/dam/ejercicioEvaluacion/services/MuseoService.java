package com.salesianostriana.dam.ejercicioEvaluacion.services;

import com.salesianostriana.dam.ejercicioEvaluacion.dto.EditMuseoCmd;
import com.salesianostriana.dam.ejercicioEvaluacion.dto.MuseoResponse;
import com.salesianostriana.dam.ejercicioEvaluacion.errors.MuseoNotFoundException;
import com.salesianostriana.dam.ejercicioEvaluacion.model.Museo;
import com.salesianostriana.dam.ejercicioEvaluacion.model.MuseoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.management.monitor.MonitorSettingException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MuseoService {

    private final MuseoRepository museoRepository;

    public List<Museo> getAll(){
        return museoRepository.findAll();
    }

    public Museo getById(Long id){
        return museoRepository.findById(id).orElseThrow(() -> new MuseoNotFoundException(id));
    }

    public Museo save(Museo museo){
        return museoRepository.save(museo);
    }
}
