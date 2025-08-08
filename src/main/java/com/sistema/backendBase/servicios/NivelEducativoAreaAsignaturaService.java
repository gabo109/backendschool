package com.sistema.backendBase.servicios;

import java.util.List;

import com.sistema.backendBase.modelo.Area;
import com.sistema.backendBase.modelo.Asignatura;

public interface NivelEducativoAreaAsignaturaService {

    public List<Area> findAreasByNivelEducativoId(Long nivelId);

    public List<Asignatura> findAsignaturasByNivelAndArea(Long nivelId, Long areaId);    
    
}
