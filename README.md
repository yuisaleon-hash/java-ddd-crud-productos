API de Clientes y Productos

El proyecto utiliza arquitectura Domain Driven Design (DDD) para separar la lógica de negocio, la aplicación y la infraestructura. es una **API REST desarrollada con Spring Boot** que permite gestionar clientes mediante operaciones CRUD.

1. Tecnologías utilizadas
- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Flyway
- Maven
- IntelliJ IDEA
- Postman

2 Ejecución del proyecto en IntelliJ IDEA
      Clonar el repositorio
      en bash
      git clone https://github.com/yuisaleon-hash/java-ddd-crud-productos
      cd java-ddd-crud-productos

3. Crear base de datos en PostgreSQL; db08

Abrir pgAdmin y ejecutar:
CREATE DATABASE clientes;

4. Configurar la conexión a la base de datos
      Ir al archivo:
      src/main/resources/application.properties
      Configurar los datos de conexión:
      properties
      spring.datasource.url=jdbc:postgresql://localhost:5432/productos_db
      spring.datasource.username=postgres
      spring.datasource.password=tu_password
      spring.jpa.hibernate.ddl-auto=update
      spring.jpa.show-sql=true
      server.port=8000


5. Ejecutar el proyecto en IntelliJ
6. Abrir el proyecto en **IntelliJ IDEA**.
7. Buscar la clase principal: DemoDddCrudProductosApplication
8. Hacer clic derecho sobre la clase.
9.Seleccionar:
   Run 'DemoDddCrudProductosApplication'
10.Verificar que la aplicación inició correctamente
      En la consola aparecerá:
      Tomcat started on port(s): 8000
      Started DemoDddCrudProductosApplication
      La aplicación estará disponible en http://localhost:8000
11.Endpoints de la API
Base URL:http://localhost:8000/api/clientes
CREAR CLIENTE

**POST**
```
POST : URL:http://localhost:8000/api/clientes
```
Body JSON:
```json
{
"nombre": "Maria",
"apellido": "Lopez",
"email": "maria@email.com",
"telefono": "912345678"
}
```
---

LISTAR CLIENTES
**GET**
GET URL:http://localhost:8000/api/clientes

BUSCAR CLIENTE POR ID
**GET**
GET /api/clientes/{id}
Ejemplo:
GET URL:http://localhost:8000/api/clientes/1

ACTUALIZAR CLIENTE
**PUT**
PUT URL:http://localhost:8000/api/clientes/{id}
Body JSON:
```json
{
"nombre": "Maria",
"apellido": "Gomez",
"email": "maria@email.com",
"telefono": "999888777"
}

ELIMINAR CLIENTE
**DELETE**
DELETE URL:http://localhost:8000/api/clientes/{id}

Arquitectura del proyecto
El proyecto sigue una arquitectura basada en **DDD (Domain Driven Design)**:

Cliente (Postman)
↓
Controller
↓
UseCase
↓
Repository
↓
JPA Repository
↓
Base de datos


