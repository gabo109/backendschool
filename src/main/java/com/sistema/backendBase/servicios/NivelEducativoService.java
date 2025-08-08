package com.sistema.backendBase.servicios;

import java.util.List;

import com.sistema.backendBase.modelo.NivelEducativo;

public interface NivelEducativoService {

    public List<NivelEducativo> findByActivo(boolean activo);

    public NivelEducativo create(NivelEducativo nivelEducativo);

    public NivelEducativo update(NivelEducativo nivelEducativo);

    public void delete(Long id);

    public List<NivelEducativo> findAll();
}
