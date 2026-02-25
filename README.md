# 🍃☕ PROYECTO SPRING BOOT ☕🍃

## 💡 IDEA DE LA APLICACIÓN 💡
**Aplicación que servirá para administrar las tareas del hogar.**
Se darán de alta tareas con una fecha y descripción, usuarios a los cuales se les asignarán las tareas y direcciones las cuales pertenecerán a los usuarios.

### 🔧 Funcionalidades 🔧
- **Registrar** tareas, usuarios y direcciones.
- **Listar** tareas, usuarios y direcciones.
- **Actualizar** tareas, usuarios y direcciones.
- **Eliminar** tareas, usuarios y direcciones.
- Asignar tareas a usuarios y direcciones.
- Asignar direcciones a usuarios.
- Iniciar sesión como usuario.

Tablas de la base de datos: **usuarios**, **direcciones** y **tareas**.

---
---


## 💾 TABLAS DE LA BASE DE DATOS 💾
### 👨 Usuarios 👨
|      CAMPO      |     TIPO      |   RESTRICCIONES                                               |
|   :---------:   |   :-------:   | :---------------------------------------------                |
|   `username`    |    VARCHAR    |  `PRIMARY KEY`, longitud: 5-20                                |
|   `nombre`      |    VARCHAR    |  `NOT NULL`                                                   |
|   `apellidos`   |    VARCHAR    |  -                                                            |
|   `email`       |    VARCHAR    |  `NOT NULL`, `UNIQUE`, debe contener @ y terminar en .com/.es |
|   `password`    |    VARCHAR    |  `NOT NULL`, longitud: 5-20                                   |
|   `roles`       |    VARCHAR    |  Valores: `ADMIN` / `USER`                                    |

### 🏠 Direcciones 🏠
|      CAMPO      |     TIPO      |   RESTRICCIONES                                  |
|   :---------:   |   :-------:   | :-----------------------------------------       |
|   `idDireccion` |    NUMBER     | `PRIMARY KEY`, Autoincremento                    |
|   `calle`       |    VARCHAR    | `NOT NULL`                                       |
|   `numero`      |    NUMBER     | `NOT NULL`, debe ser mayor que 0                 |
|   `codPostal`   |    VARCHAR    | `NOT NULL`, exactamente 5 dígitos                |
|   `municipio`   |    VARCHAR    | `NOT NULL`                                       |
|   `provincia`   |    VARCHAR    | `NOT NULL`, debe ser una provincia de Andalucía  |
|   `username`    |    VARCHAR    | `FOREIGN KEY`                                    |

### 📃 Tareas 📃
|      CAMPO      |     TIPO      |   RESTRICCIONES                         |
|   :---------:   |   :-------:   | :-----------------------------------    |
|   `idTarea`     |    NUMBER     | `PRIMARY KEY`, Autoincremento           |
|   `nombre`      |    VARCHAR    | `NOT NULL`                              |
|   `descripcion` |    TEXT       | -                                       |
|   `estado`      |    BOOLEAN    | Por defecto `false`                     |
|   `fechaFin`    |    DATETIME   | No puede ser anterior a la fecha actual |
|   `username`    |    VARCHAR    | `FOREIGN KEY`                           |
|   `idDireccion` |    NUMBER     | `FOREIGN KEY`                           |

---
---


## 📑 DIAGRAMA ENTIDAD-RELACIÓN 📑
+ **Usuario (1:1) <- Tiene (1:N) ->  Direccion (1:N)**
+ **Usuario (1:1) <- Realiza (1:N) -> Tarea (0:N)**
+ **Direccion (1:1) <- Contiene (1:N) -> Tarea (0:N)**

```mermaid
erDiagram
  Usuario }|--|| Direccion : Tiene
  Usuario ||--o{ Tarea : Realiza
  Direccion ||--o{ Tarea : Contiene
  Usuario {
    String username PK
    String nombre
    String apellidos
    String email
    String password
    String roles
  }
  Direccion {
    int idDireccion PK
    String calle
    int numero
    String codPostal
    String municipio
    String provincia
    Usuario username FK
  }
  Tarea {
    int idTarea PK
    String nombre
    String descripcion
    boolean estado
    LocalDateTime fechaFin
    Usuario username FK
    Direccion idDireccion FK
  }
```

---
---


## 🔗 ENDPOINTS 🔗
### 👨 UsuarioController 👨
|   MÉTODO   |      ENDPOINT                        |   DESCRIPCIÓN                     |   ACCESO   |
|  :------:  |   :-------------------------------   | :---------------------------      | :--------: |
|   GET      |   `/usuarios/yo`                     |  Perfil usuario (propio)          |  USER      |
|   PUT      |   `/usuarios/yo`                     |  Actualizar usuario (propio)      |  USER      |
|   DELETE   |   `/usuarios/yo`                     |  Eliminar usuario (propio)        |  USER      |
|   GET      |   `/usuarios`                        |  Listar usuarios (todos)          |  ADMIN     |
|   GET      |   `/usuarios/{username}`             |  Ver usuario (cualquiera)         |  ADMIN     |
|   PUT      |   `/usuarios/{username}`             |  Actualizar usuario (cualquiera)  |  ADMIN     |
|   DELETE   |   `/usuarios/{username}`             |  Eliminar usuario (cualquiera)    |  ADMIN     |
|   GET      |   `/usuarios/{username}/direcciones` |  Listar dirección (cualquiera)    |  ADMIN     |
|  DELETE    |   `/usuarios/{username}/direcciones` |  Eliminar dirección (cualquiera)  |  ADMIN     |
|   GET      |   `/usuarios/{username}/tareas`      |  Listar tareas (cualquiera)       |  ADMIN     |
|  DELETE    |   `/usuarios/{username}/tareas`      |  Eliminar tarea (cualquiera)      |  ADMIN     |

### 🏠 DireccionController 🏠
|   MÉTODO  |      ENDPOINT                         |   DESCRIPCIÓN                     |   ACCESO   |
|  :------: |   :--------------------------------   | :-----------------------------    | :--------: |
|  POST     |   `/direcciones`                      |  Registrar dirección (propia)     |  USER      |
|  GET      |   `/direcciones`                      |  Listar dirección (propia)        |  USER      |
|  PUT      |   `/direcciones/{id}`                 |  Actualizar dirección (propia)    |  USER      |
|  DELETE   |   `/direcciones/{id}`                 |  Eliminar dirección (propia)      |  USER      |

### 📃 TareaController 📃
|   MÉTODO   |      ENDPOINT                        |   DESCRIPCIÓN                     |   ACCESO   |
|  :------:  |   :-------------------------------   | :------------------------         | :--------: |
|  POST      |   `/tareas`                          |  Registrar tarea (propia)         |  USER      |
|  GET       |   `/tareas`                          |  Listar tareas (propias)          |  USER      |
|  PUT       |   `/tareas/{id}`                     |  Actualizar tarea (propia)        |  USER      |
|  DELETE    |   `/tareas/{id}`                     |  Eliminar tarea (propia)          |  USER      |

### 🔒 AuthController 🔒
|   MÉTODO   |      ENDPOINT                        |   DESCRIPCIÓN                     |   ACCESO   |
|  :------:  |   :-------------------------------   | :---------------------------      | :--------: |
|   POST     |   `/auth/login`                      |  Inicio de sesión                 |  Público   |
|   POST     |   `/auth/registro`                   |  Registrar usuario                |  Público   |

---
---


## 🧠 LÓGICA DE NEGOCIO 🧠
### 👨 Usuarios 👨
- `username` es la **clave primaria** de la **tabla Usuarios**.
- `username` debe tener una **longitud: 5-20** caracteres.
- `nombre` **no puede ser nulo**.
- `email` **no puede ser nulo** y tiene que ser **único**, además, debe contener **@** y terminar en **.com/es**.
- `password` **no puede ser nulo**, debe tener una **longitud: 5-20** caracteres que solo pueden ser **alfanuméricos**, y quedará hasheada en la base de datos.
- Hay dos tipos de roles: `USER` o `ADMIN` (el rol por defecto será `USER`).
- Un `USER` puede **ver**, **actualizar** y **eliminar** su perfil.
- Un `ADMIN` puede **listar**, **ver**, **modificar** y **eliminar** a todos los **usuarios**.
- Cualquiera puede **registrarse** e **iniciar sesión**.
- Hay un campo llamado `repetirPassword` que solo se usa en el registro para verificar `password`, y debe coincidir exactamente con él.
- **Un usuario** puede tener **varias direcciones**.
- **Un usuario** puede tener **ninguna o varias tareas**.
- Si un **usuario** es **eliminado**, también se eliminan sus **tareas** y **direcciones** (relación fuerte).

### 🏠 Direcciones 🏠
- `idDireccion` es la **Clave Primaria** de la **tabla Direcciones** y tiene autoincremento.
- `calle` **no puede ser nulo**.
- `numero` **no puede ser nulo** y debe ser **mayor que 0**.
- `codPostal` **no puede ser nulo** y debe tener exactemente **5 dígitos**.
- `municipio` **no puede ser nulo**.
- `provincia` **no puede ser nulo** y debe ser una de **Andalucía**.
- `username` es la **clave foránea** de la **tabla Usuarios**.
- Un `USER` puede **registrar**, **listar**, **actualizar** y **eliminar** sus **direcciones**.
- Un `ADMIN` puede **listar** y **eliminar** todas las **direcciones**.
- **Una dirección** está puede estar asociada a **un usuario**.

### 📃 Tareas 📃
- `idTarea` es la **Clave Primaria** de la **tabla Tareas** y tiene autoincremento.
- `nombre` **no puede ser nulo**.
- `estado` por defecto es `false`.
- `fechaFin` **no puede ser anterior a la fecha actual**.
- `username` e `idDireccion` son las **claves foráneas** de la **tabla Tareas**.
- Un `USER` puede **registrar**, **listar**, **actualizar** y **eliminar** sus **tareas**.
- Un `ADMIN` puede **listar** y **eliminar** todas las **tareas**.
- **Una tarea** solo puede asignarse a **un usuario** y **una dirección**.

---
---


## 🆗 CÓDIGOS HTTP ❌
|    CÓDIGO    |      NOMBRE               |   USO                                                                          |
|  :--------:  |   :------------:          | :------------------------------------------------------------------------      |
|  `200`       |   `OK`                    |  Solicitud realizada correctamente.                                            |
|  `201`       |   `Created`               |  Recurso creado correctamente.                                                 |
|  `204`       |   `No Content`            |  Solicitud realizada correctamente, no es necesario salir de la página actual. |
|  `400`       |   `Bad Request`           |  Solicitud no procesada por un error del cliente.                              |
|  `401`       |   `Unauthorized`          |  Solicitud no realizada por falta de credenciales de autorización.             |
|  `403`       |   `Forbidden`             |  Solicitud denegada por lógica de la aplicación.                               |
|  `404`       |   `Not Found`             |  No se puede encontrar el recurso solicitado.                                  |
|  `422`       |   `Unprocessable Content` |  El servidor no pudo procesar las instrucciones contenidas en la solicitud.    |
|  `500`       |   `Internal Server Error` |  Un error en el servidor le impidió cumplir con la solicitud.                  |

---
---


## 🔒 RESTRICCIONES DE SEGURIDAD 🔓
- Cualquier acción con excepción de **Registrar usuarios** e **Inicio de sesión** requiere un usuario.
- Los `USER` pueden **ver**, **actualizar** y **eliminar** sus datos.
- Los `ADMIN` pueden **listar**, **ver**, **modificar** y **eliminar** todos los **usuarios**.
- Los `USER` pueden **registrar**, **listar**, **actualizar** y **eliminar** sus **direcciones**.
- Los `ADMIN` pueden **listar** y **eliminar** todas las **direcciones**.
- Los `USER` pueden **registrar**, **listar**, **actualizar** y **eliminar** sus **tareas**.
- Los `ADMIN` pueden **listar** y **eliminar** todas las **tareas**.

⚠️ Uso de Spring Security con cifrado asimétrico por clave pública y privada con JWT para el control de acceso. ⚠️

---
---


## ⚙️ CONFIGURACIÓN Y DEPENDENCIAS ⚙️
Para ejecutar la aplicación en entorno local es necesario un **servidor local** corriendo MySQL (como XAMPP), y configurar:
- `application.properties` : Configuración de la conexión a la base de datos y las claves RSA.
- `build.gradle.kts`: Dependencias.
