package com.sistema.backendBase.servicios.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sistema.backendBase.modelo.InformacionDocente;
import com.sistema.backendBase.repositorios.InformacionDocenteRepository;
import com.sistema.backendBase.servicios.InformacionDocenteService;

@Service
public class InformacionDocenteServiceImpl implements InformacionDocenteService {

    @Autowired
    private InformacionDocenteRepository informacionDocenteRepository;

    @Override
    public InformacionDocente findByUsuario(String usuario) {
        return informacionDocenteRepository.findByUsuario(usuario);
    }

    @Override
    public InformacionDocente guardarInformacion(InformacionDocente informacionDocente) {
        return informacionDocenteRepository.save(informacionDocente);
    }

}
