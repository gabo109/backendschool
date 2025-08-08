package com.sistema.backendBase.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sistema.backendBase.modelo.NivelEducativo;

public interface NivelEducativoRepository extends JpaRepository<NivelEducativo, Long> {

    public List<NivelEducativo> findByActivo(boolean activo);

}
