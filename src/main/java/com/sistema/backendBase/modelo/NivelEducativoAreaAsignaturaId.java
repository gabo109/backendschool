package com.sistema.backendBase.modelo;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class NivelEducativoAreaAsignaturaId implements Serializable {
    private Long nivelEducativo;
    private Long area;
    private Long asignatura;

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof NivelEducativoAreaAsignaturaId))
            return false;
        NivelEducativoAreaAsignaturaId that = (NivelEducativoAreaAsignaturaId) o;
        return Objects.equals(nivelEducativo, that.nivelEducativo) &&
                Objects.equals(area, that.area) &&
                Objects.equals(asignatura, that.asignatura);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nivelEducativo, area, asignatura);
    }
}
