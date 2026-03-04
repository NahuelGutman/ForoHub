<h1 align="center">ForoHub API</h1>

---

<p align="center">

<img src="https://img.shields.io/badge/Java-17-orange?logo=openjdk"/>
<img src="https://img.shields.io/badge/SpringBoot-3.x-brightgreen?logo=springboot"/>
<img src="https://img.shields.io/badge/Security-JWT-green?logo=springsecurity"/>
<img src="https://img.shields.io/badge/Auth-JWT-blue?logo=jsonwebtokens"/>
<img src="https://img.shields.io/badge/MySQL-Database-blue?logo=mysql"/>
<img src="https://img.shields.io/badge/Hibernate-ORM-orange?logo=hibernate"/>
<img src="https://img.shields.io/badge/Flyway-Migrations-red?logo=flyway"/>
<img src="https://img.shields.io/badge/Maven-Build-red?logo=apachemaven"/>
<img src="https://img.shields.io/badge/Postman-API%20Testing-orange?logo=postman"/>

</p>


---

# Sobre el proyecto

**ForoHub API** es una API REST desarrollada con **Java y Spring Boot** que permite gestionar un foro de discusión donde los usuarios pueden:

- Crear tópicos
- Consultar tópicos
- Actualizar tópicos
- Eliminar tópicos

La aplicación implementa **autenticación con JWT** y control de acceso mediante **Spring Security**.

Este proyecto fue desarrollado como parte del **Challenge Backend de Alura + Oracle Next Education**.

---

# Tecnologías utilizadas

## Backend

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3-brightgreen?logo=springboot)
![Spring Security](https://img.shields.io/badge/SpringSecurity-Authentication-green?logo=springsecurity)
![JWT](https://img.shields.io/badge/JWT-Token-blue?logo=jsonwebtokens)

## Base de datos

![MySQL](https://img.shields.io/badge/MySQL-Database-blue?logo=mysql)
![Hibernate](https://img.shields.io/badge/Hibernate-ORM-orange?logo=hibernate)
![Flyway](https://img.shields.io/badge/Flyway-Migrations-red?logo=flyway)

## Herramientas

![Maven](https://img.shields.io/badge/Maven-Build-red?logo=apachemaven)
![Postman](https://img.shields.io/badge/Postman-API%20Testing-orange?logo=postman)
![Git](https://img.shields.io/badge/Git-VersionControl-black?logo=git)
![GitHub](https://img.shields.io/badge/GitHub-Repository-black?logo=github)

---

#  Arquitectura

La aplicación está organizada siguiendo una **arquitectura por capas**.


### Descripción de capas

| Capa | Responsabilidad |
|-----|----------------|
| Controller | Manejo de endpoints REST |
| Service | Lógica de negocio |
| Repository | Acceso a base de datos |
| Entity | Representación de tablas |
| DTO | Transferencia de datos |
| Security | Autenticación JWT |
| Exception | Manejo de errores |

---

# Seguridad JWT

El sistema utiliza **JSON Web Tokens (JWT)** para autenticar usuarios.

### Flujo de autenticación

Cliente
│
POST /login
│
Spring Security valida credenciales
│
Genera JWT
│
Cliente guarda token
│
Authorization: Bearer TOKEN
│
Acceso a endpoints protegidos


---

#  Endpoints

##  Autenticación

### POST `/login`

#### Request

```json
{
  "email": "admin@forohub.com",
  "password": "123456"
} 
````

---

## Tópicos
### GET
#### Obtener todos los tópicos

```[
  {
    "id": 1,
    "titulo": "Problema con Spring Boot",
    "mensaje": "No puedo iniciar la aplicación",
    "curso": "Spring Boot"
  }
]
```

---

### POST Crear tópico

#### Requiere autenticación.

*Authorization: Bearer TOKEN*

```{
"titulo": "Nuevo tópico",
"mensaje": "Contenido del tópico",
"curso": "Spring Security"
}
```

---

### Actualizar tópico
### PUT

Requiere autenticación.


--- 


### Eliminar tópico
### DELETE /topicos/{id}

Requiere autenticación.

--- 

# Base de datos

La base de datos utiliza MySQL con migraciones gestionadas por Flyway.

**Migraciones**
```
V1__create_table_usuarios.sql
V2__create_table_topicos.sql
V3__insert_admin.sql
```
---

# Instalación
Clonar el repositorio

```
git clone 

https://github.com/TU_USUARIO/forohub-api.git
```

--- 

# Testing

Las pruebas de la API pueden realizarse utilizando Postman.

Flujo de prueba:

- Realizar login

- Copiar token JWT

- Utilizar token en Authorization

--- 

# Estructura del proyecto
src
* controller
* domain
  * topico
  * usuario
* infra
  * security
  * exception
* resources
  * db
    *  migration
  * application.properties

---
# Autor

Proyecto desarrollado como parte del programa:

Oracle Next Education + Alura Latam.