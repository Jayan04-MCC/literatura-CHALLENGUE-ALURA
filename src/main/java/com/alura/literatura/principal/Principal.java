package com.alura.literatura.principal;

import com.alura.literatura.model.DatosGutendex;
import com.alura.literatura.model.DatosLibro;
import com.alura.literatura.model.Libro;
import com.alura.literatura.repository.LibroRepository;
import com.alura.literatura.service.ConsumoApi;
import com.alura.literatura.service.ConvierteDatos;
import org.springframework.transaction.annotation.Transactional;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private final ConsumoApi consumoApi = new ConsumoApi();
    private final Scanner teclado = new Scanner(System.in);
    private final String URL_BASE = "https://gutendex.com/books/?search=";
    private final ConvierteDatos conversor = new ConvierteDatos();
    private final LibroRepository repository;
    public Principal(LibroRepository libroRepository) {
        this.repository = libroRepository;
    }
    public void showMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    1 - Buscar libro por titulo
                    2 - Listar libros registrados
                    3 - Listar Autores Registrados
                    4 - Listar Autores vivos en un determinado año \s
                    5 - Listar libros por idioma\s
                    0 - Salir
                   \s""";
            System.out.println(menu);
            try {
                opcion = teclado.nextInt();
            } catch (Exception e) {
                System.out.println("⚠️ Ingresa un número válido.");
                teclado.nextLine(); // limpia la entrada incorrecta
                continue; // vuelve al inicio del bucle
            }
            teclado.nextLine();

            switch (opcion) {
                case 1:
                    buscarLibro();
                    break;
                case 2:
                    listarLibrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosUnAnio();
                    break;
                case 5:
                    listarLibrosIdioma();
                case 0:
                    System.out.println("Cerrando la aplicación...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }


    }

    private void listarLibrosIdioma() {

        System.out.println("Selecciona un idioma para listar libros:");
        System.out.println("1. es - Español");
        System.out.println("2. pt - Portugués");
        System.out.println("3. en - Inglés");
        System.out.print("Ingrese el número correspondiente al idioma: ");
        var opcion = teclado.nextLine();
        String idioma;
        switch (opcion) {
            case "1":
                idioma = "es";
                break;
            case "2":
                idioma = "pt";
                break;
            case "3":
                idioma = "en";
                break;
            default:
                System.out.println("Opción inválida");
                return; // Salir si la opción no es válida
        }
        List<Libro> libros = repository.findByIdiomaNative(idioma);

        if (libros != null && !libros.isEmpty()) {
            System.out.println("Libros encontrados en el idioma " + idioma + ":");
            libros.stream()
                    .map(Libro::getTitulo)
                    .forEach(System.out::println);
        } else {
            System.out.println("No se encontraron libros en el idioma especificado.");
        }

    }

    private void listarAutoresVivosUnAnio() {
        System.out.println("Ingresa el año para listar autores vivos:");
        int anio;
        try {
            anio = teclado.nextInt();
            teclado.nextLine(); // Limpiar el buffer
        } catch (Exception e) {
            System.out.println("⚠️ Ingresa un año válido.");
            teclado.nextLine(); // Limpiar el buffer
            return; // Salir si la entrada no es válida
        }

        List<Libro> libros = repository.findByAnioNacimiento(anio);
        if (libros.isEmpty()) {
            System.out.println("No hay autores vivos en el año " + anio);
        } else {
            System.out.println("Autores vivos en el año " + anio + ":");
            libros.stream()
                    .flatMap(libro -> libro.getAutores().stream())
                    .distinct()
                    .forEach(autor -> System.out.println(autor.getNombre()));
        }
    }

    private void listarAutoresRegistrados() {
        List<Libro> libros = repository.findAll();
        if (libros.isEmpty()) {
            System.out.println("No hay autores registrados.");
        } else {
            System.out.println("Autores registrados:");
            libros.stream()
                    .flatMap(libro -> libro.getAutores().stream())
                    .distinct()
                    .forEach(autor -> System.out.println(autor.getNombre()));
        }
    }

    @Transactional(readOnly = true)
    private void listarLibrosRegistrados() {
        List<Libro> libros = repository.findAll();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
        } else {
            System.out.println("Libros registrados:");
            for (Libro libro : libros) {
                System.out.println(libro.getTitulo());
                // no accedas a libro.getAutores() aquí, para evitar forzar carga
            }
        }
    }


    private DatosGutendex getDatosGuntex(){
        System.out.println("Ingresa el título del libro que deseas buscar:");
        var titulo = teclado.nextLine();
        String json = "";
        try{
            String tituloCodificado = URLEncoder.encode(titulo, StandardCharsets.UTF_8);
            json = consumoApi.obtenerDatos(URL_BASE+tituloCodificado);
        }
        catch (Exception e) {
            System.out.println("⚠️ Error al buscar el libro. Asegúrate de que el título sea correcto.");
        }
        System.out.println(json);
        return conversor.obtenerDatos(json, DatosGutendex.class);
    }

    private void buscarLibro() {
        try {
            Libro libro = getMejorLibro();

            if (libro == null) {
                System.out.println("⚠️ No se encontraron libros con ese título.");
                return;
            }

            if (!repository.existsByTituloIgnoreCase(libro.getTitulo())) {
                repository.save(libro);
                System.out.println("✅ Libro guardado correctamente.");
            } else {
                System.out.println("⚠️ El libro ya está registrado en la base de datos.");
            }

        } catch (Exception e) {
            System.out.println("⚠️ Ocurrió un error al buscar o guardar el libro: " + e.getMessage());
        }
    }


    private Libro getMejorLibro(){
        DatosGutendex datosGutendex = getDatosGuntex();
        List<Libro> libros = datosGutendex.results().stream()
                .map(Libro::new)
                .toList();

        return libros.stream()
                .max(Comparator.comparingInt(Libro::getDescargas))
                .orElse(null);

    }



}
