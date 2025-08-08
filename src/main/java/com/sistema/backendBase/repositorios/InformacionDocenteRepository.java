package com.sistema.backendBase.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sistema.backendBase.modelo.InformacionDocente;


public interface InformacionDocenteRepository extends JpaRepository<InformacionDocente, Long> {

    /*@Query("SELECT DISTINCT inf.area FROM InformacionDocente inf WHERE inf.usuario = :usuario")
    InformacionDocente findInformacionDocenteByUsuario(String usuario);*/

    public InformacionDocente findByUsuario(String usuario);

}
