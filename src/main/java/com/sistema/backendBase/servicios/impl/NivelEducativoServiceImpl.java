package com.sistema.backendBase.servicios.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sistema.backendBase.modelo.NivelEducativo;
import com.sistema.backendBase.repositorios.NivelEducativoRepository;
import com.sistema.backendBase.servicios.NivelEducativoService;

@Service
public class NivelEducativoServiceImpl implements NivelEducativoService {

    @Autowired
    private NivelEducativoRepository nivelEducativoRepository;

    @Override
    public List<NivelEducativo> findByActivo(boolean activo) {
        return nivelEducativoRepository.findByActivo(activo);
    }

    @Override
    public NivelEducativo create(NivelEducativo nivelEducativo) {
        return nivelEducativoRepository.save(nivelEducativo);
    }

    @Override
    public NivelEducativo update(NivelEducativo nivelEducativo) {
        NivelEducativo nivel = getNivelById(nivelEducativo.getId());
        if (nivel != null) {
            nivel.setDescripcion(nivelEducativo.getDescripcion());
            nivel.setNombre(nivelEducativo.getNombre());
            nivel.setActivo(nivelEducativo.isActivo());
            return nivelEducativoRepository.save(nivel);
        } else {
            return new NivelEducativo();
        }
    }

    @Override
    public void delete(Long id) {
        nivelEducativoRepository.deleteById(id);
    }

    public NivelEducativo getNivelById(Long id) {
        return nivelEducativoRepository.findById(id).orElse(null);
    }

    @Override
    public List<NivelEducativo> findAll() {
        return nivelEducativoRepository.findAll();
    }
}
