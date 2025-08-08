package com.sistema.backendBase.servicios;

import java.util.List;
import com.sistema.backendBase.modelo.Area;

public interface AreaService {

    public Area create(Area area);

    public Area update(Area area);

    public void delete(Long id);    

    public List<Area> findAll();
}
