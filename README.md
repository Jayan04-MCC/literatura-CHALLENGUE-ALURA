# Literatura - API de Libros

Este proyecto es una API desarrollada en Java utilizando Spring Boot, diseñada para gestionar información sobre libros y autores, integrando datos externos mediante consumo de APIs (como Gutendex). El objetivo es facilitar la consulta, almacenamiento y manipulación de datos literarios, ideal para bibliotecas, aplicaciones educativas o entusiastas de la literatura.

## Tabla de Contenidos

- [Características](#características)
- [Tecnologías Utilizadas](#tecnologías-utilizadas)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Instalación](#instalación)
- [Configuración](#configuración)
- [Uso](#uso)
- [Endpoints Principales](#endpoints-principales)
- [Ejemplo de Consumo](#ejemplo-de-consumo)
- [Pruebas](#pruebas)
- [Contribuciones](#contribuciones)
- [Licencia](#licencia)

---

## Características

- Gestión de libros y autores.
- Consumo de API externa (Gutendex) para obtener información literaria.
- Persistencia de datos con JPA/Hibernate.
- Arquitectura limpia: controladores, servicios, repositorios y DTOs.
- Pruebas unitarias con JUnit.
- Configuración flexible mediante `application.properties`.

## Tecnologías Utilizadas

- Java 17+
- Spring Boot
- Maven
- JPA/Hibernate
- RESTful API
- JUnit (pruebas)
- Gutendex API (integración externa)

## Estructura del Proyecto

```
src/
  main/
    java/
      com/alura/literatura/
        LiteraturaApplication.java
        config/
        controller/
          BookController.java
        dto/
        model/
          Autor.java
          DatosAutor.java
          DatosGutendex.java
          DatosLibro.java
          Libro.java
        principal/
          Principal.java
        repository/
          LibroRepository.java
        service/
          ConsumoApi.java
          ConvierteDatos.java
          IConvierteDatos.java
    resources/
      application.properties
test/
  java/
    com/alura/literatura/
      LiteraturaApplicationTests.java
```

- **controller/**: Controladores REST.
- **model/**: Entidades y modelos de datos.
- **repository/**: Interfaces de acceso a datos.
- **service/**: Lógica de negocio y consumo de APIs externas.
- **dto/**: Objetos de transferencia de datos.
- **principal/**: Clase principal para ejecución.

## Instalación

1. Clona el repositorio:
   ```bash
   git clone https://github.com/tuusuario/literatura.git
   ```
2. Accede al directorio del proyecto:
   ```bash
   cd literatura
   ```
3. Compila el proyecto con Maven:
   ```bash
   ./mvnw clean install
   ```
4. Ejecuta la aplicación:
   ```bash
   ./mvnw spring-boot:run
   ```

## Configuración

Edita el archivo `src/main/resources/application.properties` para configurar la conexión a la base de datos y otros parámetros de la aplicación.

Ejemplo:
```
spring.datasource.url=jdbc:h2:mem:literatura
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
```

## Uso

La API expone endpoints para consultar, crear y listar libros y autores. Puedes interactuar con la API usando herramientas como Postman, curl o desde tu frontend.

## Endpoints Principales

- `GET /api/books`: Lista todos los libros.
- `POST /api/books`: Agrega un nuevo libro.
- `GET /api/authors`: Lista todos los autores.
- `GET /api/books/{id}`: Consulta un libro por ID.
- `GET /api/books/search?title={title}`: Busca libros por título.

## Ejemplo de Consumo

Consulta todos los libros:
```bash
curl -X GET http://localhost:8080/api/books
```

Agregar un libro:
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Cien años de soledad","autor":"Gabriel García Márquez"}'
```

## Pruebas

Ejecuta las pruebas unitarias con Maven:
```bash
./mvnw test
```

## Contribuciones

¡Las contribuciones son bienvenidas! Puedes abrir issues o enviar pull requests para mejorar la funcionalidad, corregir errores o agregar documentación.

## Licencia

Este proyecto está bajo la licencia MIT. Consulta el archivo LICENSE para más detalles.

