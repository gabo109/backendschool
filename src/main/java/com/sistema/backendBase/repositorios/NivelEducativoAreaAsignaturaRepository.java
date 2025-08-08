package com.sistema.backendBase.repositorios;

import com.sistema.backendBase.modelo.Area;
import com.sistema.backendBase.modelo.Asignatura;
import com.sistema.backendBase.modelo.NivelEducativoAreaAsignatura;
import com.sistema.backendBase.modelo.NivelEducativoAreaAsignaturaId;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface NivelEducativoAreaAsignaturaRepository extends JpaRepository<NivelEducativoAreaAsignatura, NivelEducativoAreaAsignaturaId> {
    
    @Query("SELECT DISTINCT nea.area FROM NivelEducativoAreaAsignatura nea WHERE nea.nivelEducativo.id = :nivelId")
    List<Area> findAreasByNivelEducativoId(Long nivelId);

    @Query("SELECT nea.asignatura FROM NivelEducativoAreaAsignatura nea WHERE nea.nivelEducativo.id = :nivelId AND nea.area.id = :areaId")
    List<Asignatura> findAsignaturasByNivelAndArea(Long nivelId, Long areaId);

}
