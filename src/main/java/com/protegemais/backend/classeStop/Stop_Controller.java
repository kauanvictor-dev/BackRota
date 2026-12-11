package com.protegemais.backend.classeStop;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping ("/stop")
public class Stop_Controller {

    private final Stop_Repository stop_Repository;

    public Stop_Controller(Stop_Repository stop_Repository) {
        this.stop_Repository = stop_Repository;
    }

    @GetMapping
    public List<Stop_Model> listStop() {
        return stop_Repository.findAll();
    }

    @GetMapping
    public Stop_Model buscarStop(@PathVariable String id) {
        return stop_Repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Erro"));
    }
       
}