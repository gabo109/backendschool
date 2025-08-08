package com.sistema.backendBase.servicios.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sistema.backendBase.modelo.Area;
import com.sistema.backendBase.modelo.Asignatura;
import com.sistema.backendBase.repositorios.NivelEducativoAreaAsignaturaRepository;
import com.sistema.backendBase.servicios.NivelEducativoAreaAsignaturaService;

@Service
public class NivelEducativoAreaAsignaturaServiceImpl implements NivelEducativoAreaAsignaturaService {

     @Autowired
     private NivelEducativoAreaAsignaturaRepository nivelEducativoAreaAsignaturaRepository;

     @Override
     public List<Area> findAreasByNivelEducativoId(Long nivelId) {
         return nivelEducativoAreaAsignaturaRepository.findAreasByNivelEducativoId(nivelId);
     }

     @Override
     public List<Asignatura> findAsignaturasByNivelAndArea(Long nivelId, Long areaId) {
        return nivelEducativoAreaAsignaturaRepository.findAsignaturasByNivelAndArea(nivelId, areaId);
     }
}
