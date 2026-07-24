# TechAndes E-commerce REST API

Esta es la API REST backend para la gestión del catálogo de productos y creación de pedidos de **TechAndes**.

## 🚀 Tecnologías

*   **Java 17**
*   **Spring Boot 3.x**
*   **Spring Data JPA & Hibernate**
*   **MySQL**
*   **MapStruct** (Mapeo automático Entity ↔ DTO)
*   **Lombok**
*   **SpringDoc OpenAPI / Swagger** (Documentación de API)
*   **Bean Validation**

## 🏛️ Arquitectura

El proyecto sigue una arquitectura estricta por capas:
*   `controller`: Expone la API REST, documentada con Swagger. Nunca expone ni recibe entidades JPA.
*   `service`: Contiene toda la lógica de negocio, validaciones y reglas estrictas (ej. transaccionalidad).
*   `repository`: Acceso a datos con Spring Data JPA.
*   `entity`: Modelo de dominio.
*   `dto`: Objetos de Transferencia de Datos.
*   `mapper`: Interfaces MapStruct para aislar el modelo interno del externo.
*   `exception`: Manejo centralizado de errores (`@RestControllerAdvice`).

### Reglas de Negocio Implementadas

1.  **Transaccionalidad**: El pedido es todo-o-nada (`@Transactional`). Si falta stock, se hace rollback.
2.  **Línea de Pedido Fuerte**: Entidad intermedia real con atributos propios (`cantidad`, `precioUnitario`, `subtotal`).
3.  **Inmutabilidad de Precios**: El precio se "congela" en el pedido para proteger el histórico.
4.  **Cálculo Seguro**: El servidor calcula siempre subtotales y totales. Nunca se acepta el total desde el cliente.
5.  **Eliminación Segura**: HTTP 409 (Conflict) al intentar borrar categorías con productos o productos ya pedidos.
6.  **Tipos Precisos**: `BigDecimal` para todo valor monetario.

## ⚙️ Configuración y Ejecución

### 1. Requisitos Previos
*   Tener instalado **Java 17** y **Maven** (o usar el wrapper `mvnw` incluido).
*   Tener **MySQL** ejecutándose en el puerto `3306`.

### 2. Base de Datos
La aplicación creará automáticamente la base de datos `techandes_db` si no existe.
Asegúrate de configurar las credenciales en `src/main/resources/application.yaml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/techandes_db?createDatabaseIfNotExist=true
    username: root
    password: tu_password_aqui # <--- Modifica esto según tu entorno
```

### 3. Levantar el proyecto
Abre una terminal en la raíz del proyecto y ejecuta:

```bash
# En Windows (CMD/PowerShell)
.\mvnw spring-boot:run

# En Linux/Mac
./mvnw spring-boot:run
```

## 📖 Documentación de la API (Swagger)

Una vez que la aplicación esté corriendo, puedes acceder a la interfaz de Swagger UI para probar los endpoints:

👉 **[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**

### Endpoints Principales

*   `GET /api/productos/buscar` - Búsqueda avanzada con filtros (categoría, precio, etiqueta).
*   `POST /api/pedidos` - Crea un pedido (requiere ID de cliente y lista de productos con cantidad).
*   CRUD completo disponible bajo `/api/clientes`, `/api/categorias`, `/api/etiquetas` y `/api/productos`.
