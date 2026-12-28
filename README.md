# Carrito de compras - API REST

Proyecto desarrollado para la Práctica 04.1, Fase I, de la asignatura Programación y Plataformas Web de la Universidad Politécnica Salesiana.

El objetivo es implementar el backend de un carrito de compras utilizando Spring Boot. La aplicación permite registrar y consultar clientes y productos, crear carritos, agregar productos y actualizar sus cantidades.

## Tecnologías utilizadas

- Java 21
- Spring Boot 4.2.1
- Spring Web MVC
- Spring Data JPA y Hibernate
- H2 Database
- Maven
- IntelliJ IDEA
- Postman

## Estructura del proyecto

```text
carrito/
├── src/main/java/ec/edu/ups/carrito/
│   ├── controllers/
│   ├── dto/
│   ├── exceptions/
│   ├── models/
│   ├── repositories/
│   ├── services/
│   └── CarritoApplication.java
├── src/main/resources/
│   └── application.properties
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

- **Controllers:** reciben las solicitudes HTTP y devuelven las respuestas.
- **Services:** contienen la lógica de negocio.
- **Repositories:** permiten acceder a la base de datos mediante JPA.
- **Models:** representan las entidades Cliente, Producto, Carrito y DetalleCarrito.
- **DTO:** permiten enviar y recibir los datos de la API.
- **Exceptions:** manejan errores como la búsqueda de un recurso inexistente.

## Cómo ejecutar el proyecto

1. Tener instalado JDK 21.
2. Abrir en IntelliJ IDEA la carpeta que contiene el archivo `pom.xml`.
3. Esperar a que Maven cargue las dependencias.
4. Ejecutar la clase `CarritoApplication.java`.

También se puede iniciar desde una terminal de Windows, dentro de la carpeta del proyecto:

```powershell
.\mvnw.cmd spring-boot:run
```

La API se ejecuta en:

```text
http://localhost:8080/api/v1
```

## Base de datos H2

Con la aplicación en ejecución, ingresar a la consola:

```text
http://localhost:8080/h2-console
```

| Campo | Valor |
|---|---|
| Driver Class | org.h2.Driver |
| JDBC URL | jdbc:h2:mem:carritoDB |
| User Name | sa |
| Password | Dejar vacío |

La base de datos se crea en memoria mediante JPA. Los datos se pierden al detener la aplicación.

## Endpoints

### Clientes

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/cliente` | Registrar cliente |
| GET | `/cliente` | Listar clientes |
| GET | `/cliente/{identificacion}` | Buscar cliente por identificación |
| GET | `/cliente/buscar?texto=Ana` | Buscar por nombres o apellidos |
| PUT | `/cliente/{identificacion}` | Actualizar cliente |

### Productos

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/producto` | Registrar producto |
| GET | `/producto` | Listar productos |
| GET | `/producto/{codigo}` | Buscar producto por código |
| GET | `/producto/buscar?nombre=Mouse` | Buscar por nombre |
| GET | `/producto/precio?minimo=10&maximo=60` | Buscar por rango de precios |
| PUT | `/producto/{codigo}` | Actualizar producto |

### Carrito de compras

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/carrito` | Crear carrito de un cliente |
| GET | `/carrito` | Listar carritos |
| GET | `/carrito/{id}` | Consultar carrito por ID |
| GET | `/carrito/cliente/{identificacion}` | Consultar carritos de un cliente |
| POST | `/carrito/{carritoId}/productos` | Agregar producto al carrito |
| PUT | `/carrito/{carritoId}/productos/{productoCodigo}` | Actualizar cantidad |
| GET | `/carrito/{carritoId}/productos` | Consultar productos del carrito |

Todas las rutas se agregan a la dirección base `http://localhost:8080/api/v1`.

## Ejemplo de uso en Postman

En las solicitudes POST y PUT se utiliza Body > raw > JSON.

### 1. Registrar un cliente

**POST** `http://localhost:8080/api/v1/cliente`

```json
{
  "identificacion": "0000000001",
  "nombres": "Ana María",
  "apellidos": "Torres",
  "correo": "ana@example.com",
  "direccion": "Cuenca",
  "telefono": "0900000001"
}
```

### 2. Registrar un producto

**POST** `http://localhost:8080/api/v1/producto`

```json
{
  "codigo": "P001",
  "nombre": "Mouse",
  "descripcion": "Mouse USB",
  "precio": 15.50,
  "cantidadDisponible": 20
}
```

### 3. Crear un carrito

**POST** `http://localhost:8080/api/v1/carrito`

```json
{
  "clienteIdentificacion": "0000000001"
}
```

El identificador del carrito se genera automáticamente. En los siguientes ejemplos se supone que el ID devuelto es 1; se debe utilizar el ID real de la respuesta.

### 4. Agregar producto al carrito

**POST** `http://localhost:8080/api/v1/carrito/1/productos`

```json
{
  "productoCodigo": "P001",
  "cantidad": 2
}
```

### 5. Actualizar la cantidad

**PUT** `http://localhost:8080/api/v1/carrito/1/productos/P001`

```json
{
  "cantidad": 6
}
```

### 6. Consultar los productos del carrito

**GET** `http://localhost:8080/api/v1/carrito/1/productos`

## Pruebas realizadas

Las pruebas P1 a P19 se realizaron mediante Postman para comprobar los endpoints. En P20 se consultaron las tablas en H2 para verificar los registros.

Los códigos de respuesta utilizados son:

- `200 OK`: consulta exitosa.
- `201 Created`: recurso creado.
- `204 No Content`: actualización exitosa sin cuerpo de respuesta.
- `404 Not Found`: recurso no encontrado.
- `409 Conflict`: conflicto por un registro duplicado.

## Autor

Erick Josue Yunga Chimbo  
Universidad Politécnica Salesiana - Sede Cuenca  
Carrera de Computación  
Programación y Plataformas Web
