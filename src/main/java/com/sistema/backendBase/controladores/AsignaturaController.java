package com.sistema.backendBase.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sistema.backendBase.modelo.Asignatura;
import com.sistema.backendBase.servicios.AsignaturaService;

@RestController
@RequestMapping("/asignatura")
@CrossOrigin("*")
public class AsignaturaController {

    @Autowired
    private AsignaturaService asignaturaService;

    @GetMapping("/all")
    public ResponseEntity<List<Asignatura>> getAllAsignaturas() {
        List<Asignatura> asignaturas = asignaturaService.findAll();
        return ResponseEntity.ok(asignaturas); // 200 OK
    }  

    @PostMapping("/add")
    public ResponseEntity<Asignatura> createAsignatura(@RequestBody Asignatura asignatura) {
        Asignatura createdAsignatura = asignaturaService.create(asignatura);
        return new ResponseEntity<>(createdAsignatura, HttpStatus.CREATED); // 201 Created
    }

    @PutMapping("/update")
    public ResponseEntity<Asignatura> updateAsignatura(@RequestBody Asignatura asignatura) {
        Asignatura updatedAsignatura = asignaturaService.update(asignatura);
        return ResponseEntity.ok(updatedAsignatura); // 200 OK
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteAsignatura(@PathVariable("id") Long id) {
        asignaturaService.delete(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }    
    
}
