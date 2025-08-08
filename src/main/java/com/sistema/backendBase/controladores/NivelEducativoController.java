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

import com.sistema.backendBase.modelo.Area;
import com.sistema.backendBase.modelo.Asignatura;
import com.sistema.backendBase.modelo.NivelEducativo;
import com.sistema.backendBase.servicios.NivelEducativoAreaAsignaturaService;
import com.sistema.backendBase.servicios.NivelEducativoService;

@RestController
@RequestMapping("/nivel-educativo")
@CrossOrigin("*")
public class NivelEducativoController {

    @Autowired
    private NivelEducativoService nivelEducativoService;

    @Autowired
    private NivelEducativoAreaAsignaturaService nivelEducativoAreaAsignaturaService;

    @GetMapping("/activos")
    public List<NivelEducativo> obtenerNivelesEducativosActivos() {
        return nivelEducativoService.findByActivo(true);
    }

    @GetMapping("/all")
    public ResponseEntity<List<NivelEducativo>> getAllNiveles() {
        List<NivelEducativo> niveles = nivelEducativoService.findAll();
        return ResponseEntity.ok(niveles); // 200 OK
    }

    @GetMapping("/{nivelId}/areas")
    public List<Area> obtenerAreasPorNivel(@PathVariable Long nivelId) {
        return nivelEducativoAreaAsignaturaService.findAreasByNivelEducativoId(nivelId);
    }

    @GetMapping("/{nivelId}/areas/{areaId}/asignaturas")
    public List<Asignatura> obtenerAreasPorNivel(@PathVariable Long nivelId,
            @PathVariable Long areaId) {
        return nivelEducativoAreaAsignaturaService.findAsignaturasByNivelAndArea(nivelId, areaId);
    }

    @PostMapping("/add")
    public ResponseEntity<NivelEducativo> createNivelEducativo(@RequestBody NivelEducativo nivelEducativo) {
        NivelEducativo createdNivelEducativo = nivelEducativoService.create(nivelEducativo);
        return new ResponseEntity<>(createdNivelEducativo, HttpStatus.CREATED); // 201 Created
    }

    @PutMapping("/update")
    public ResponseEntity<NivelEducativo> updateNivelEducativo(@RequestBody NivelEducativo nivelEducativo) {
        NivelEducativo updatedNivelEducativo = nivelEducativoService.update(nivelEducativo);
        return ResponseEntity.ok(updatedNivelEducativo); // 200 OK
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteNivelEducativo(@PathVariable("id") Long id) {
        nivelEducativoService.delete(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

}
