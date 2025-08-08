package com.sistema.backendBase.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "informacionDocente")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InformacionDocente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;    
    private String usuario;
    @ManyToOne
    @JoinColumn(name = "nivel_educativo_id", referencedColumnName = "id")    
    private NivelEducativo nivelEducativo;
    @ManyToOne
    @JoinColumn(name = "area_id", referencedColumnName = "id")    
    private Area area;
    @ManyToOne
    @JoinColumn(name = "asignatura_id", referencedColumnName = "id")
    private Asignatura asignatura;
    private String curso;
    private String paralelo;    
    private String anioLectivo;   

}
