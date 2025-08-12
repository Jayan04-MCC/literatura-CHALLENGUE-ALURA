package com.alura.literatura.repository;

import com.alura.literatura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository<Libro,Long> {

    boolean existsByTituloIgnoreCase(String titulo);
    @Query(value = """
    SELECT l.* FROM libros l
    LEFT JOIN autores a ON l.id = a.libro_id
    LEFT JOIN libro_idioma li ON l.id = li.libro_id
    WHERE LOWER(li.idioma) = LOWER(:idioma)
    """, nativeQuery = true)
    List<Libro> findByIdiomaNative(@Param("idioma") String idioma);

    @Query("SELECT l FROM Libro l JOIN l.autores a WHERE a.anioNacimiento = :anio")
    List<Libro> findByAnioNacimiento(@Param("anio") int anio);

}
