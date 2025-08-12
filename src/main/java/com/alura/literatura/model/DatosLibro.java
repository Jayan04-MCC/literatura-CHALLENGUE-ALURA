package com.alura.literatura.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;


@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosLibro(
        @JsonAlias("title") String titulo,
        @JsonAlias("authors") List<DatosAutor> autor,
        @JsonAlias("summaries") List<String> resumen,
        @JsonAlias("translators") List<Traductor> traductor,
        @JsonAlias("subjects") List<String> temas,
        @JsonAlias("bookshelves") List<String> categorias,
        @JsonAlias("languages") List<String> idioma,
        @JsonAlias("download_count") Integer descargas
        ) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Traductor(@JsonAlias("name") String nombre) { }

    public String getTraductor() {
        return traductor.isEmpty() ? "No hay traductor" : traductor.get(0).nombre;
    }

}
