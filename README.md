# Liga de Fútbol Padre Hurtado (LCFPH)

Aplicación de escritorio desarrollada en **Java (JavaFX)** con persistencia relacional en **MySQL** para centralizar la inscripción, validación y control de tarifas de clubes y equipos comunales en tres modalidades: **Fútbol 11**, **Futbolito** y **Futsal**.

## Características Principales

* **Modelo Orientado a Objetos (OOP):** Jerarquía con clase abstracta `EquipoFutbol`, subclases especializadas (`Futbol11`, `Futbolito`, `Futsal`), polimorfismo en el cálculo de inscripción (`calcularCostoInscripcion()`), interfaz `IValidableTorneo`, composición con `ClubDeportivo` y manejo de excepciones propias (`DatoInvalidoException`).
* **Interfaz Gráfica (MVC + JavaFX):** Vistas construidas en FXML (`main-view.fxml` y `form-view.fxml`) vinculadas a controladores (`MainController` y `FormController`) con actualización dinámica mediante `ObservableList` y filtros en tiempo real.
* **Arquitectura Desacoplada (DAO + Repository):** Interfaces DAO (`IEquipoFutbolDAO`, `IClubDeportivoDAO`), implementaciones concretas con consultas parametrizadas (`PreparedStatement`) contra inyección SQL, y capa intermedia `Repository` (`EquipoFutbolRepository`, `ClubDeportivoRepository`).

## Tecnologías Utilizadas

* **Lenguaje:** Java 21+
* **Interfaz Gráfica:** JavaFX
* **Base de Datos:** MySQL (esquema normalizado en `sql/schema.sql`)
* **Gestión de Dependencias:** Maven
