# API REST de gestion de proyectos

API REST desarrollada con Spring Boot para consultar y gestionar proyectos, programadores y tecnologias. Los proyectos tienen un estado y pueden relacionarse con varios programadores y tecnologias.

## Puesta en marcha

### 1. Crear la base de datos

Ejecuta [`src/main/resources/db/db.sql`](src/main/resources/db/db.sql) desde MySQL Workbench. El script crea la base `proyectosdb` y sus tablas, pero no inserta datos.

La API no tiene endpoints para crear estados. Para probar proyectos con estado, debe existir al menos un registro en `status`. Se puede ejecutar [`src/main/resources/db/data.sql`](src/main/resources/db/data.sql) en una base vacia para cargar el conjunto de datos de ejemplo. Ese script inserta tambien proyectos, programadores, tecnologias y relaciones; ejecutalo una sola vez.

### 2. Configurar la conexion

La configuracion esta en [`src/main/resources/application.yaml`](src/main/resources/application.yaml). Por defecto, la API se conecta a `jdbc:mysql://localhost:3306/proyectosdb` con usuario `root` y contraseña `root`.

Se pueden sustituir esos valores con estas variables de entorno:

| Variable | Valor por defecto |
| --- | --- |
| `DB_URL` | `jdbc:mysql://localhost:3306/proyectosdb` |
| `DB_USERNAME` | `root` |
| `DB_PASSWORD` | `root` |

Ejemplo en PowerShell:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/proyectosdb"
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "tu-contrasena"
```


### 3. Arrancar el servidor

En PowerShell o cualquier terminal:

```powershell
.\mvnw.cmd spring-boot:run
```

La API queda disponible en `http://localhost:8080`. La ruta base es `/api/v1`.

### 4. Abrir Swagger

La interfaz de Swagger UI esta disponible en:

- `http://localhost:8080/swagger-ui/index.html`
- Especificacion OpenAPI: `http://localhost:8080/v3/api-docs`

Springdoc genera la documentacion a partir de las rutas de Spring. La dependencia esta incluida en `pom.xml`.

## Modelo de datos

```mermaid
erDiagram
    STATUS ||--o{ PROJECTS : "status_id"
    PROJECTS ||--o{ TECHNOLOGIES_USED_IN_PROJECTS : "project_id"
    TECHNOLOGIES ||--o{ TECHNOLOGIES_USED_IN_PROJECTS : "tech_id"
    PROJECTS ||--o{ DEVELOPERS_WORKED_ON_PROJECTS : "project_id"
    DEVELOPERS ||--o{ DEVELOPERS_WORKED_ON_PROJECTS : "dev_id"

    STATUS {
        INT status_id PK
        VARCHAR status_name
    }
    PROJECTS {
        INT project_id PK
        VARCHAR project_name
        LONGTEXT description
        DATE start_date
        DATE end_date
        VARCHAR repository_url
        VARCHAR demo_url
        VARCHAR picture
        INT status_id FK
    }
    TECHNOLOGIES {
        INT tech_id PK
        VARCHAR tech_name
    }
    DEVELOPERS {
        INT dev_id PK
        VARCHAR dev_name
        VARCHAR dev_surname
        VARCHAR email
        VARCHAR linkedin_url
        VARCHAR github_url
    }
    TECHNOLOGIES_USED_IN_PROJECTS {
        INT technologies_tech_id PK, FK
        INT projects_project_id PK, FK
    }
    DEVELOPERS_WORKED_ON_PROJECTS {
        INT developers_dev_id PK, FK
        INT projects_project_id PK, FK
    }
```

- **Estado y proyectos (1:n):** un estado puede estar asociado a muchos proyectos; cada proyecto tiene como maximo un estado, mediante `projects.status_id`. En el esquema actual esa columna permite `NULL`.
- **Proyectos y tecnologias (n:m):** se guarda en `technologies_used_in_projects`, con las columnas `technologies_tech_id` y `projects_project_id`.
- **Proyectos y programadores (n:m):** se guarda en `developers_worked_on_projects`, con las columnas `developers_dev_id` y `projects_project_id`.
- Las tablas intermedias solo representan las relaciones; NO tienen endpoints ni se exponen como entidades independientes.

## Endpoints

Todas las rutas usan el prefijo `/api/v1`. Los ejemplos de cuerpos JSON se encuentran en [`postman-bodies/`](postman-bodies/). Para las respuestas de proyecto, el DTO incluye `status`, `developers` y `technologies`.

| Metodo | Ruta | Descripcion y ejemplo de peticion | Respuesta de exito | Otros codigos |
| --- | --- | --- | --- | --- |
| `GET` | `/projects` | Obtener todos los proyectos. Sin body. Ejemplo: `GET /api/v1/projects`. | `200 OK`, lista de proyectos con estado, programadores y tecnologias. | - |
| `GET` | `/projects/{word}` | Buscar proyectos cuyo nombre contiene `word` (sin distinguir mayusculas). Ejemplo: `GET /api/v1/projects/Hollow`. | `200 OK`, lista con la misma estructura que `/projects`. | - |
| `POST` | `/projects` | Crear un proyecto. Body de ejemplo: [`POST_projects.txt`](postman-bodies/POST_projects.txt). | `201 Created`, proyecto creado. | `400 Bad Request` si falta el nombre, se supera una longitud permitida o una referencia viene sin ID; `404 Not Found` si el estado, programador o tecnologia no existe. |
| `PUT` | `/projects/{id}` | Reemplazar los datos y relaciones del proyecto. Ejemplo: `PUT /api/v1/projects/5`; body: [`PUT_projects_projectId.txt`](postman-bodies/PUT_projects_projectId.txt). | `200 OK`, proyecto actualizado. | `400 Bad Request` si falta el nombre, se supera una longitud permitida o una referencia viene sin ID; `404 Not Found` si el proyecto o una referencia no existe. |
| `DELETE` | `/projects/{id}` | Eliminar un proyecto. Ejemplo: `DELETE /api/v1/projects/1`. Sin body. | `204 No Content`; tambien elimina los vinculos del proyecto. | `404 Not Found` si no existe el proyecto; `500` ante un error de persistencia no previsto. |
| `POST` | `/developers` | Crear un programador. Body: [`POST_developers.txt`](postman-bodies/POST_developers.txt). | `201 Created`, por ejemplo `{"id":7,"name":"Ada","surname":"Lovelace",...}`. | `400 Bad Request` si falta nombre/apellido o se supera una longitud permitida. |
| `DELETE` | `/developers/{id}` | Eliminar un programador. Ejemplo: `DELETE /api/v1/developers/7`. Sin body. | `204 No Content`. | `404 Not Found` si no existe; `409 Conflict` si esta asociado a algun proyecto. |
| `POST` | `/technologies` | Crear una tecnologia. Body: [`POST_technologies.txt`](postman-bodies/POST_technologies.txt). | `201 Created`, por ejemplo `{"techId":11,"techName":"Kotlin"}`. | `400 Bad Request` si falta el nombre o se supera su longitud permitida. |
| `DELETE` | `/technologies/{techId}` | Eliminar una tecnologia. Ejemplo: `DELETE /api/v1/technologies/11`. Sin body. | `204 No Content`. | `404 Not Found` si no existe; `409 Conflict` si esta asociada a algun proyecto. |
| `GET` | `/projects/status/{statusId}` | Obtener proyectos de un estado. Ejemplo: `GET /api/v1/projects/status/2`. Sin body. | `200 OK`, lista de proyectos. | `404 Not Found` si no existe el estado. |
| `POST` | `/projects/{projectId}/developers/{devId}` | Asignar un programador a un proyecto. Ejemplo: `POST /api/v1/projects/1/developers/6`. Sin body; ver [`POST_projects_assign_developer_NO_BODY.txt`](postman-bodies/POST_projects_assign_developer_NO_BODY.txt). | `200 OK`, proyecto actualizado. | `404 Not Found` si no existe el proyecto o programador. |
| `GET` | `/developers/ranking` | Obtener programadores ordenados por numero de proyectos, de mayor a menor. Sin body. | `200 OK`, lista de programadores con `devId`, `devName` y `projectCount`; incluye los que tienen cero proyectos. | - |

Los controladores devuelven `ResponseEntity`. Las rutas de busqueda y ranking devuelven listas vacias con `200 OK` cuando no hay resultados.

Los servicios validan los campos requeridos antes de guardar: `name` del proyecto (maximo 45 caracteres), `name` y `surname` del programador (45 cada uno) y `techName` (45). Tambien comprueban las longitudes de URLs (255), email y perfiles externos (255) para que los datos no excedan las columnas de la base. Los campos opcionales pueden omitirse.

### Ejemplos de cuerpos y respuestas

Ejemplo abreviado de un proyecto creado:

```json
{
  "name": "Proyecto de demostracion",
  "status": {
    "statusId": 2
  },
  "developers": [
    {
      "id": 6
    }
  ],
  "technologies": [
    {
      "techId": 3
    }
  ]
}
```

La respuesta `201 Created` contiene el proyecto, con los campos de los objetos relacionados resueltos desde la base de datos:

```json
{
  "id": 6,
  "name": "Proyecto de demostracion",
  "status": {
    "statusId": 2,
    "statusName": "En desarrollo"
  },
  "developers": [
    {
      "id": 6,
      "name": "Sebastian",
      "surname": "Kalemba"
    }
  ],
  "technologies": [
    {
      "techId": 3,
      "techName": "C#"
    }
  ]
}
```

Ejemplo de respuesta del ranking:

```json
[
  {
    "devId": 1,
    "devName": "Ari",
    "projectCount": 1
  },
  {
    "devId": 7,
    "devName": "Ada",
    "projectCount": 0
  }
]
```

Las respuestas `204 No Content` no llevan cuerpo, un error en una peticion no detiene el servidor.

## Comportamiento de relaciones y borrados

- En un `POST` o `PUT` de proyecto, las relaciones se indican por ID. Los servicios verifican los IDs y resuelven las entidades existentes antes de guardar.
- Un ID relacionado inexistente produce `404 Not Found`. Una referencia incluida sin ID produce `400 Bad Request`.
- En un `PUT`, el body representa el estado completo del proyecto: si se omite `developers` o `technologies`, esa relacion queda vacia; si se omite `status`, queda `null`.
- Al borrar un proyecto, Hibernate elimina sus filas de las tablas intermedias; no elimina los programadores ni las tecnologias relacionadas.
- Se impide borrar programadores o tecnologias que sigan vinculados a proyectos. La API responde `409 Conflict` y conserva el registro y sus relaciones. Tras borrar o actualizar los proyectos para quitar esos vinculos, se puede reintentar el borrado.
- Los IDs inexistentes de proyecto, programador o tecnologia al borrar producen `404 Not Found`.

## Estructura del proyecto

```text
src/main/java/com/example/ProyectoApi/
  controller/          Rutas REST y respuestas ResponseEntity
    converter/         Conversion entre DTOs y entidades
    dto/               Modelos de entrada y salida HTTP
  persistance/
    model/             Entidades JPA y relaciones
    repository/        Acceso a datos con Spring Data JPA
  service/             Interfaces de servicios
    Impl/              Logica de aplicacion y validacion de referencias
src/main/resources/
  application.yaml     Conexion y configuracion de JPA
  db/db.sql            Esquema de la base de datos
  db/data.sql          Datos de ejemplo opcionales
postman-bodies/        Cuerpos JSON y guia de pruebas manuales
```

La aplicacion sigue la separacion Controlador-Servicio-Repositorio. Los controladores traducen HTTP y DTOs; los servicios aplican reglas y consultan los repositorios; las entidades representan las tablas y asociaciones JPA. Los conversores se ocupan del mapeo de campos, mientras que la resolucion y validacion de referencias se realiza en los servicios.

## Pruebas manuales

La guia de Postman esta en [`postman-bodies/GUIA_postman.txt`](postman-bodies/GUIA_postman.txt). Incluye el orden recomendado, los IDs de los datos de ejemplo y las comprobaciones de `400`, `404` y `409`. Las peticiones sin body estan listadas en [`postman-bodies/REQUESTS_without_body.txt`](postman-bodies/REQUESTS_without_body.txt).

## Flujo Git

El flujo previsto mantiene `main` para la version final y `develop` para integracion. Cada entidad se trabaja en su rama `feature/status`, `feature/technology`, `feature/developer` o `feature/project`, y se integra primero en `develop`. Cuando la integracion esta lista, se incorpora `develop` a `main`.
