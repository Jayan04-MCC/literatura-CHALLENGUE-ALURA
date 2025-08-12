package com.alura.literatura.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "autores")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Integer anioNacimiento;
    private Integer anioFallecimiento;
    @ManyToOne
    private Libro libro;

    public Autor(DatosAutor datos) {
        this.nombre = datos.nombre();
        this.anioNacimiento = datos.anioNacimiento();
        this.anioFallecimiento = datos.anioFallecimiento();
    }
}
