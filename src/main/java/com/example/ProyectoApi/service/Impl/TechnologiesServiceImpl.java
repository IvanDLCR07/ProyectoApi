package com.example.ProyectoApi.service.Impl;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.ProyectoApi.persistance.model.Technologies;
import com.example.ProyectoApi.persistance.repository.TechnologiesRepository;
import com.example.ProyectoApi.service.TechnologiesService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TechnologiesServiceImpl implements TechnologiesService {
    
    private final TechnologiesRepository technologiesRepository;

    @Override
    public Technologies createTechnologies(Technologies technologies) {
        InputValidation.requireText(technologies.getTechName(), "techName", 45);
        technologies.setTechId(null); 
        return technologiesRepository.save(technologies);
    }

    @Override
    @Transactional
    public Technologies deleteTechnologies(Long techId) {
        Technologies technologies = technologiesRepository.findById(techId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tecnología no encontrada"));
        if (technologies.getProjects() != null && !technologies.getProjects().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede borrar una tecnología asignada a proyectos");
        }
        technologiesRepository.delete(technologies);
        return technologies;
    }

}
