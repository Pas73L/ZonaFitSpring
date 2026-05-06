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
 ├── modelo/         -> Entidad Cliente (JPA)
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

Ejecuta el script `schema.sql` que esta en la raiz del proyecto. Crea la base, la tabla `cliente` y carga 5 registros de ejemplo.

```bash
mysql -u root -p < schema.sql
```

O desde MySQL Workbench, abre `schema.sql` y ejecutalo.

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
- Buscar cliente por ID
- Agregar cliente
- Modificar cliente
- Eliminar cliente

## Capturas

_(Agrega aqui capturas de pantalla de las tres versiones cuando subas el proyecto)_

## Autor

**Jonathan Jimenez** - jjimenezdiaz96@gmail.com

## Licencia

Proyecto educativo de libre uso.
