
# Proyecto de Control de Asistencia - Acceso Seguro (Backend)

## Intregrantes

- [Jose Corredor](https://github.com/MementoMoriReload)
- [Antonella Gonzalez](https://github.com/Antoogg)
- [Alexander Valdes](https://github.com/alexanderRaulvaldes)

## Información General

### Arquitectura
Frontend React → API Gateway (Puerto 8080) → auth-service (Puerto 8081) → edificio (Puerto 8082) → persona (Puerto 8083) → acceso-service (Puerto 8084) → Base de Datos MySQL **Acceso_db**.

### Documentación Swagger

[Auth-Service Swagger ](http://localhost:8081/doc/swagger-ui/index.html#/)

[Edificio Swagger](http://localhost:8082/doc/swagger-ui/index.html#/)

### Roles
- Administrador
- Jefe de Operaciones
- Supervisor
- Guardia  
- Empleado 

## Endpoints

#### AuthController 
#### Registro

```http
  POST api/v1/auth/registro
```

| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `rut` | `string` | **Required**. RUT|
| `nombre` | `string` | **Required**. nombre|
| `email` | `string` | **Required**. email|
| `pass` | `string` | **Required**. contraseña|
| `rol` | `Rol(enum)` | rol|


#### Login
```http
  POST api/v1/auth/login
```

| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `username` | `string` | **Required**. Rut o correo|
| `password` | `string` | **Required**. Contraseña|

#### EdificioController
#### Listar Edificios

```http
  GET /api/v1/edificio
```

#### Obtener edificio por ID

```http
  GET /api/v1/edificio/{id}
```
| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `id` | `String` | **Required**. ID del edificio |

#### PersonaController
#### Listar Personas

```http
  GET /api/v1/persona
```

#### Listar Personas por Edificio
```http
  GET /api/v1/persona/{edificioId}
```
| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `edificioId` | `String` | **Required**. ID del edificio |

#### Listar Personas por Edificio
```http
  GET /api/v1/persona/{edificioId}
```
| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `edificioId` | `String` | **Required**. ID del edificio |

#### Crear o actualizar Persona por Edificio
```http
  PUT /api/v1/persona/{edificioId}/{rut}
```
| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `edificioId` | `String` | **Required**. ID del edificio |
| `rut` | `String` | **Required**. RUT de la persona |
| `nomPersona` | `String` | **Required**. Nombre de la persona|
| `estado` | `Estado(enum)` | **Required**. Estado de la persona|
| `visitante` | `Boolean` | **Required**. Es o no es Visitante|

#### Eliminar persona de un edificio por su RUT

```http
  DELETE /api/v1/persona/{edificioId}/{rut}
```

| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `edificioId` | `String` | **Required**. Id del edificio |
| `rut` | `String` | **Required**. RUT de la persona|



#### PersonaController
#### Listar Personas por Edificio
```http
  POST /api/v1/movimiento
```
| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `nomPersona` | `String` | **Required**. Nombre de la persona|
| `rut` | `String` | **Required**. RUT de la persona|
| `edificioId` | `String` | **Required**. ID del edificio|
| `tipo` | `TipoMovimiento(enum)` | **Required**. tipo de Movimiento de la persona|
| `visitante` | `Boolean` | **Required**. Es o no es Visitante|
## 

![Logo](https://thumb.wikimedia.org/wikipedia/commons/thumb/a/aa/Logo_DuocUC.svg/1280px-Logo_DuocUC.svg.png?utm_source=es.wikipedia.org&utm_campaign=index&utm_content=thumbnail)

