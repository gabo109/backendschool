package com.sistema.backendBase.servicios;

import java.util.List;
import com.sistema.backendBase.modelo.Asignatura;

public interface AsignaturaService {

    public Asignatura create(Asignatura asignatura);

    public Asignatura update(Asignatura asignatura);

    public void delete(Long id);      

    public List<Asignatura> findAll();
}
