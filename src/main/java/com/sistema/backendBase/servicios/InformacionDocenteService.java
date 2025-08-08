package com.sistema.backendBase.servicios;

import com.sistema.backendBase.modelo.InformacionDocente;

public interface InformacionDocenteService {
    public InformacionDocente findByUsuario(String usuario);

    public InformacionDocente guardarInformacion(InformacionDocente informacionDocente);
}
