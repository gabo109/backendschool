package com.sistema.backendBase.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sistema.backendBase.modelo.InformacionDocente;
import com.sistema.backendBase.servicios.InformacionDocenteService;

@RestController
@RequestMapping("/informacion-docente")
@CrossOrigin("*")
public class InformacionDocenteController {

    @Autowired
    private InformacionDocenteService informacionDocenteService;

    @PostMapping("/add")
    public ResponseEntity<InformacionDocente> createInformacionDocente(@RequestBody InformacionDocente informacionDocente) {
        InformacionDocente createdInformacionDocente = informacionDocenteService.guardarInformacion(informacionDocente);
        return new ResponseEntity<>(createdInformacionDocente, HttpStatus.CREATED);
    }    

    @PutMapping("/update")
    public ResponseEntity<InformacionDocente> updateInformacionDocente(@RequestBody InformacionDocente informacionDocente) {
        InformacionDocente createdInformacionDocente = informacionDocenteService.guardarInformacion(informacionDocente);
        return new ResponseEntity<>(createdInformacionDocente, HttpStatus.OK);
    }     

    @GetMapping("/{usuario}")
    public InformacionDocente obtenerInformacionDocente(@PathVariable String usuario) {
        return informacionDocenteService.findByUsuario(usuario);
    }

}
