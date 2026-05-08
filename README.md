# Zona Fit (GYM) - Sistema de Gestion de Clientes

Aplicacion Java con **Spring Boot 3.4** para la administracion de clientes de un gimnasio. El proyecto cuenta con tres frentes de ejecucion: una version de **consola**, una interfaz grafica de **escritorio (Swing + FlatLaf)** y una version **web (Spring Web + PrimeFaces / JoinFaces)**.

## Tecnologias

- Java 21
- Spring Boot 3.4.3
- Spring Data JPA + Hibernate
- MySQL 8
- PrimeFaces / JoinFaces 5.4.3
- Swing + FlatLaf (UI de escritorio)
- Lombok
- Maven

## Estructura del proyecto

```
src/main/java/gm/zona_fit/
 ├── modelo/         -> Entidad Cliente (JPA) + TipoMembresia (enum)
 ├── repositorio/    -> ClienteRepositorio (Spring Data)
 ├── servicio/       -> Capa de logica de negocio
 ├── controlador/    -> IndexControlador (web)
 ├── gui/            -> ZonaFitForma (Swing)
 ├── ZonaFitApplication.java   -> Version consola
 ├── ZonaFitSwing.java         -> Version escritorio
 └── ZonaFitWeb.java           -> Version web
```

## Requisitos previos

- JDK 21
- Maven 3.9+ (o usa el wrapper `./mvnw`)
- MySQL 8.x corriendo en `localhost:3306`

## Instalacion

### 1. Clonar el repositorio

```bash
git clone https://github.com/<tu-usuario>/ZonaFitSpring.git
cd ZonaFitSpring
```

### 2. Crear la base de datos

Ejecuta el script `schema.sql` que esta en la raiz del proyecto. Crea la base, la tabla `clientes` y carga registros de ejemplo.

```bash
mysql -u root -p < schema.sql
```

O desde MySQL Workbench, abre `schema.sql` y ejecutalo.

> **Nota:** La columna `membresia` debe ser de tipo `VARCHAR(20)`. Si tienes una version antigua con tipo `INT`, ejecuta:
> ```sql
> ALTER TABLE clientes MODIFY COLUMN membresia VARCHAR(20);
> ```

### 3. Configurar credenciales

Copia la plantilla de configuracion y editala con tus datos:

```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

Edita `application.properties` y ajusta `spring.datasource.username` y `spring.datasource.password`.

> Tambien puedes pasar los valores via variables de entorno: `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`.

### 4. Ejecutar

Hay tres clases `main` segun la version que quieras correr. Antes de ejecutar, **descomenta** la anotacion `@SpringBootApplication` de la clase deseada (y comenta la de las otras dos).

```bash
# Compilar
./mvnw clean package -DskipTests

# Ejecutar
./mvnw spring-boot:run
```

- Version **consola**: `ZonaFitApplication.java` -> menu interactivo en terminal
- Version **escritorio**: `ZonaFitSwing.java` -> abre ventana Swing
- Version **web**: `ZonaFitWeb.java` -> disponible en `http://localhost:8080`

## Funcionalidades

- Listar clientes
- Agregar cliente
- Modificar cliente
- Eliminar cliente
- **Filtrado global** en tiempo real sobre nombre, apellido y membresía
- **Ordenamiento** ascendente/descendente por columna (Id, Nombre, Apellido, Membresía)
- **Tipo de membresía controlado** mediante enum (`MENSUAL` / `ANUAL`) con desplegable en el formulario

## Modelo de datos

### Tabla `clientes`

| Columna    | Tipo         | Descripción                          |
|------------|--------------|--------------------------------------|
| id         | INT (PK)     | Identificador autoincremental        |
| nombre     | VARCHAR(45)  | Nombre del cliente                   |
| apellido   | VARCHAR(45)  | Apellido del cliente                 |
| membresia  | VARCHAR(20)  | Tipo de membresía: `MENSUAL` o `ANUAL` |

### Enum `TipoMembresia`

```java
public enum TipoMembresia {
    MENSUAL("Mensual"),
    ANUAL("Anual");
}
```

Los valores se almacenan como texto (`MENSUAL` / `ANUAL`) gracias a la anotacion `@Enumerated(EnumType.STRING)` en la entidad `Cliente`.

## Cambios recientes

### v1.1 — Mejoras en la version web

#### Membresía como enum controlado
- Se creó el enum `TipoMembresia` con las opciones `MENSUAL` y `ANUAL`
- La columna `membresia` en MySQL se cambió de `INT` a `VARCHAR(20)`
- La entidad `Cliente` usa `@Enumerated(EnumType.STRING)` para mapear el enum automáticamente
- El formulario de alta/edición muestra un desplegable (`p:selectOneMenu`) en lugar de un campo de texto libre

#### Filtrado y ordenamiento en el DataTable
- Se agregó un buscador global con `id="globalFilter"` (nombre reservado de PrimeFaces)
- Se configuraron los atributos `globalFilterOnly="true"`, `lazy="false"` y `filterDelay="300"` en el DataTable
- Cada columna tiene `filterBy` para que el buscador sepa qué campos comparar
- Todas las columnas tienen `sortBy` para ordenamiento ascendente/descendente al hacer clic en el encabezado

#### Correcciones en el DataTable
- Los botones Editar y Eliminar se unificaron en una columna "Acciones" con `exportable="false"`
- Se agregó `update` en el botón Guardar para refrescar la tabla y los mensajes tras cada operación
- Se inicializa `clienteSeleccionado` en `@PostConstruct` para evitar errores de `null` al cargar la página
- Se agrego `life` al componente `p:growl` para controlar el tiempo de visibilidad de las alertas

## Capturas

![img.png](img.png)
![img_1.png](img_1.png)
![img_2.png](img_2.png)

## Autor

**Jonathan Jimenez** - jjimenezdiaz96@gmail.com

## Licencia

Proyecto educativo de libre uso.