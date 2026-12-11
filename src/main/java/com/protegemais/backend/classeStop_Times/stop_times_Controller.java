package com.protegemais.backend.classeStop_Times;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/stop_times")

public class stop_times_Controller {

    public final stop_times_Repository stop_timesRepository;

    public stop_times_Controller(stop_times_Repository stop_timesRepository) {
        this.stop_timesRepository = stop_timesRepository;
    }

   @GetMapping
    public List<stop_times_Model> stop_time() {
        return stop_timesRepository.findAll();
    }

    @GetMapping("/stop_times{id}")
    public stop_times_Model buscarStop_TimesPorID(@PathVariable Long id) {
        return stop_timesRepository.findById(id)
        .orElseThrow(()-> new RuntimeException("BuscarStop_Times não encontrado"));
    }
    
}
