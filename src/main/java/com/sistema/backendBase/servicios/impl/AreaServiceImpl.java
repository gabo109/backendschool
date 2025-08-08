package com.sistema.backendBase.servicios.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sistema.backendBase.modelo.Area;
import com.sistema.backendBase.repositorios.AreaRepository;
import com.sistema.backendBase.servicios.AreaService;

@Service
public class AreaServiceImpl implements AreaService {

    @Autowired
    private AreaRepository areaRepository;

    @Override
    public List<Area> findAll() {
        return areaRepository.findAll();
    }

    @Override
    public Area create(Area area) {
        return areaRepository.save(area);
    }

    @Override
    public Area update(Area areaOriginal) {
        Area area = getAreaById(areaOriginal.getId());
        if (area != null) {
            area.setNombre(areaOriginal.getNombre());
            area.setActivo(areaOriginal.isActivo());
            return areaRepository.save(area);
        } else {
            return new Area();
        }
    }

    public Area getAreaById(Long id) {
        return areaRepository.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        areaRepository.deleteById(id);
    }
    
}
