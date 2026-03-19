# Spring Boot CRUD - Products API

API REST desarrollada con Spring Boot para la gestión de productos.
Este proyecto forma parte de mi portafolio backend y aplica buenas prácticas como uso de DTOs, mappers y manejo global de excepciones.

---

## 🚀 Tecnologías utilizadas

* Java 17
* Spring Boot 3.5.12
* Spring Data JPA
* MySQL
* Maven
* DTO + Mapper (manual)
* Validaciones con Jakarta Validation
* Manejo global de excepciones

---

## 📌 Funcionalidades

* Crear productos
* Listar productos
* Obtener producto por ID
* Actualizar productos
* Eliminar productos
* Validación de datos
* Manejo de errores centralizado

---

## 📂 Estructura del proyecto

```
src/main/java/com/omar/portafolio/
├── controllers
├── services
├── repositories
├── entities
├── dtos
├── mappers
└── exceptions
```

---

## ⚙️ Configuración

Antes de ejecutar el proyecto, debes configurar la conexión a la base de datos.

### 🔧 Pasos:

1. Crear base de datos en MySQL:

```sql
CREATE DATABASE crud_products;
```

2. Copiar el archivo:

```
src/main/resources/application-example.properties
```

3. Renombrarlo a:

```
application.properties
```

4. Configurar tus credenciales:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/crud_products
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_PASSWORD
```

---

## 🧱 Base de datos

El proyecto incluye:

* `schema.sql` → creación de tablas
* `data.sql` → datos de prueba

Estos archivos se ejecutan automáticamente al iniciar la aplicación.

---

## 🧪 Endpoints 

| Método | Endpoint           | Descripción         |
| ------ | ------------------ | ------------------- |
| GET    | /api/products      | Listar productos    |
| GET    | /api/products/{id} | Obtener producto    |
| POST   | /api/products      | Crear producto      |
| PUT    | /api/products/{id} | Actualizar producto |
| DELETE | /api/products/{id} | Eliminar producto   |

---

## ⚠️ Manejo de errores

La API implementa manejo global de excepciones utilizando `@RestControllerAdvice`.

Ejemplo de error:

```json
{
  "error": "Producto no encontrado con id: 1"
}
```

---

## 👨‍💻 Autor

Omar Vergara
Ingeniero en Computación e Infomática

Proyecto desarrollado como parte de aprendizaje backend con Java y Spring Boot.

