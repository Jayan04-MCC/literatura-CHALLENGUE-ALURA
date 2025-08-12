package com.alura.literatura.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "libros")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(columnDefinition = "TEXT")
    private List<String> resumen;
    @Column(unique = true)
    private String titulo;
    private String traductor;
    @ElementCollection
    private List<String> temas;
    @ElementCollection
    private List<String> categorias;
    @ElementCollection
    private List<String> idioma;
    private Integer descargas;
    @OneToMany(mappedBy = "libro", cascade = CascadeType.ALL,fetch = FetchType.LAZY )
    private List<Autor> autores;


    public Libro(DatosLibro datos) {
        this.titulo = datos.titulo();
        this.resumen = datos.resumen();
        this.traductor = datos.getTraductor();
        this.temas = datos.temas();
        this.categorias = datos.categorias();
        this.idioma = datos.idioma();
        this.descargas = datos.descargas();
        this.autores = datos.autor().stream().map(autorDatos -> {
            Autor autor = new Autor(autorDatos);
            autor.setLibro(this);  // clave para relación bidireccional
            return autor;
        }).toList();
    }
}

