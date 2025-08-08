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
import com.sistema.backendBase.servicios.AreaService;

@RestController
@RequestMapping("/area")
@CrossOrigin("*")
public class AreaController {

    @Autowired
    private AreaService areaService;

    @GetMapping("/all")
    public ResponseEntity<List<Area>> getAllAreas() {
        List<Area> areas = areaService.findAll();
        return ResponseEntity.ok(areas); // 200 OK
    }    

    @PostMapping("/add")
    public ResponseEntity<Area> createArea(@RequestBody Area area) {
        Area createdArea = areaService.create(area);
        return new ResponseEntity<>(createdArea, HttpStatus.CREATED); // 201 Created
    }

    @PutMapping("/update")
    public ResponseEntity<Area> updateArea(@RequestBody Area area) {
        Area updatedArea = areaService.update(area);
        return ResponseEntity.ok(updatedArea); // 200 OK
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteArea(@PathVariable("id") Long id) {
        areaService.delete(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }    
}
