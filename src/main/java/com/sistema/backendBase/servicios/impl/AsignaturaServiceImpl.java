package com.sistema.backendBase.servicios.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sistema.backendBase.modelo.Asignatura;
import com.sistema.backendBase.repositorios.AsignaturaRepository;
import com.sistema.backendBase.servicios.AsignaturaService;

@Service
public class AsignaturaServiceImpl implements AsignaturaService {

    @Autowired
    private AsignaturaRepository asignaturaRepository;

    @Override
    public List<Asignatura> findAll() {
        return asignaturaRepository.findAll();
    }

    @Override
    public Asignatura create(Asignatura asignatura) {
        return asignaturaRepository.save(asignatura);
    }

    @Override
    public Asignatura update(Asignatura asignatura) {
        Asignatura existingAsignatura = getAsignaturaById(asignatura.getId());
        if (existingAsignatura != null) {
            existingAsignatura.setNombre(asignatura.getNombre());
            existingAsignatura.setActivo(asignatura.isActivo());
            return asignaturaRepository.save(existingAsignatura);
        } else {
            return new Asignatura();
        }
    }

    public Asignatura getAsignaturaById(Long id) {
        return asignaturaRepository.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        asignaturaRepository.deleteById(id);
    }

}
