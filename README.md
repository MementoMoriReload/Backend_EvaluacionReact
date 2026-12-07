# Proyecto de Control de Asistencia - Acceso Seguro (Backend)

## Integrantes

- [Jose Corredor](https://github.com/MementoMoriReload)
- [Antonella Gonzalez](https://github.com/Antoogg)
- [Alexander Valdes](https://github.com/alexanderRaulvaldes)
---

## Información General

- [Repositorio Frontend](https://github.com/Antoogg/Evaluacion-Pagina-React)


### Arquitectura
`Frontend React (Puerto 5173)` → `API Gateway (Puerto 8080)` → `auth-service (Puerto 8081)` y `edificio (Puerto 8082)` → `Base de Datos MySQL (Acceso_db)`



### Documentación Swagger

[Auth-Service Swagger ](http://localhost:8081/doc/swagger-ui/index.html#/)

[Edificio Swagger](http://localhost:8082/doc/swagger-ui/index.html#/)

[Persona Swagger](http://localhost:8083/doc/swagger-ui/index.html#/)

[Acceso-Service Swagger](http://localhost:8084/doc/swagger-ui/index.html#/)

### Roles
- Administrador
- Jefe de Operaciones
- Supervisor
- Guardia  
- Empleado 
---

## Instalación
1. Clona el repositorio

   ```sh
   git clone https://github.com/MementoMoriReload/Backend_EvaluacionReact
   ```
2. MySQL ejecutandose en el puerto 3306

3.  Levanta los microservicios en orden:
    - auth-service (Puerto 8081)
    - edificio (Puerto 8082)
    - persona (Puerto 8083)
    - acceso-service (Puerto 8084)
    - api-gateway (Puerto 8080)

---

## Endpoints

#### AuthController 
#### Registro

```http
  POST /api/v1/auth/registro
```

| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `rut` | `string` | **Required**. RUT|
| `nombre` | `string` | **Required**. nombre|
| `email` | `string` | **Required**. email|
| `pass` | `string` | **Required**. contraseña|
| `rol` | `Rol(enum)` | rol|

#### Cuerpo de la petición
```json
{
  "rut": "string",
  "nombre": "string",
  "email": "string",
  "pass": "string",
  "rol": "EMPLEADO"
}
```


#### Respuesta
```json
{
  "rut": "string",
  "nombre": "string",
  "email": "string",
  "rol": "EMPLEADO"
}
```

#### Login
```http
  POST /api/v1/auth/login
```
| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `username` | `string` | **Required**. Rut o correo|
| `password` | `string` | **Required**. Contraseña|

#### Cuerpo de la petición
```json
{
  "username": "string",
  "password": "string"
}
```

#### Respuesta
```json
{
  "token": "string",
  "tipo": "string",
  "expiresIn": 0,
  "usuario": {
    "rut": "string",
    "nombre": "string",
    "email": "string",
    "rol": "EMPLEADO"
  }
}
```
---

#### EdificioController
#### Listar Edificios

```http
  GET /api/v1/edificio
```
#### Respuesta

```json
[
  {
    "edificioId": "string",
    "nomEdificio": "string",
    "cantidad": 0
  }
]
```
#### Obtener edificio por ID

```http
  GET /api/v1/edificio/{id}
```
| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `id` | `String` | **Required**. ID del edificio |

#### Respuesta
```json
{
  "edificioId": "string",
  "nomEdificio": "string",
  "cantidad": 0
}
```

#### Crear edificio
```http
  POST /api/v1/edificio
```
| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `edificioId` | `String` | **Required**. ID del edificio |
| `nomEdificio` | `String` | **Required**. Nombre del edificio |
| `cantidad` | `Integer` | **Required**. Cantidad de personas  |

#### Cuerpo de la petición
```json
{
  "edificioId": "string",
  "nomEdificio": "string",
  "cantidad": 0
}
```

#### Respuesta
```json
{
  "edificioId": "string",
  "nomEdificio": "string",
  "cantidad": 0
}
```

#### Actualizar edificio por ID
```http
  PUT /api/v1/edificio/{id}
```
| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `id` | `String` | **Required**. ID del edificio |
| `nomEdificio` | `String` | **Required**. Nombre del edificio |
| `cantidad` | `Integer` | **Required**. Cantidad de personas |

#### Cuerpo de la petición
```json
{
  "nomEdificio": "string",
  "cantidad": 0
}
```

#### Respuesta
```json
{
  "edificioId": "string",
  "nomEdificio": "string",
  "cantidad": 0
}
```

#### Eliminar edificio por ID
```http
  DELETE /api/v1/edificio/{id}
```
| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `id` | `String` | **Required**. ID del edificio |
---

#### PersonaController
#### Listar Personas, agrupadas por edificio

```http
  GET /api/v1/persona
```

#### Respuesta
```json
{
  "additionalProp1": [
    {
      "nomPersona": "string",
      "rut": "string",
      "estado": "DENTRO",
      "hora": "string",
      "visitante": true
    }
  ],
  "additionalProp2": [
    {
      "nomPersona": "string",
      "rut": "string",
      "estado": "DENTRO",
      "hora": "string",
      "visitante": true
    }
  ],
  "additionalProp3": [
    {
      "nomPersona": "string",
      "rut": "string",
      "estado": "DENTRO",
      "hora": "string",
      "visitante": true
    }
  ]
}
```

#### Listar Personas de un Edificio
```http
  GET /api/v1/persona/{edificioId}
```
| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `edificioId` | `String` | **Required**. ID del edificio |

#### Respuesta
```json
[
  {
    "nomPersona": "string",
    "rut": "string",
    "estado": "DENTRO",
    "hora": "string",
    "visitante": true
  }
]
```

#### Crear o actualizar Persona de un edificio por su RUT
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

#### Cuerpo de la petición
```json
{
  "nomPersona": "string",
  "estado": "DENTRO",
  "visitante": true
}
```

#### Respuesta
```json
{
  "nomPersona": "string",
  "rut": "string",
  "estado": "DENTRO",
  "hora": "string",
  "visitante": true
}
```

#### Eliminar persona de un edificio por su RUT

```http
  DELETE /api/v1/persona/{edificioId}/{rut}
```

| Parameter | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `edificioId` | `String` | **Required**. Id del edificio |
| `rut` | `String` | **Required**. RUT de la persona|

---

#### MovimientoController
#### Registrar entrada o salida de una persona en un edificio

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

#### Cuerpo de la petición
```json
{
  "nomPersona": "string",
  "rut": "string",
  "edificioId": "string",
  "tipo": "ADENTRO",
  "visitante": true
}
```

#### Respuesta
```json
{
  "mensaje": "string",
  "persona": {
    "nomPersona": "string",
    "rut": "string",
    "estado": "DENTRO",
    "hora": "string",
    "visitante": true
  }
}
```
---

![Logo](https://thumb.wikimedia.org/wikipedia/commons/thumb/a/aa/Logo_DuocUC.svg/1280px-Logo_DuocUC.svg.png?utm_source=es.wikipedia.org&utm_campaign=index&utm_content=thumbnail)
