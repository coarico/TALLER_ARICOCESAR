# Course Management API

API RESTful para la gestión de cursos desarrollada con Spring Boot 3.4.12 y Java 17.

## 🚀 Características

- ✅ CRUD completo de cursos
- ✅ Búsqueda avanzada por múltiples criterios
- ✅ Paginación y ordenamiento
- ✅ Validaciones robustas
- ✅ Manejo centralizado de excepciones
- ✅ Contenerización con Docker
- ✅ Base de datos MySQL 8.0

## 📋 Requisitos

- Java 17+
- Maven 3.x
- MySQL 8.0
- Docker (opcional)

## 🛠️ Instalación y Ejecución

### 1. Clonar el repositorio
```bash
git clone <repository-url>
cd course
```

### 2. Configurar base de datos
```sql
CREATE DATABASE coursedb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. Configurar application.properties
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/coursedb
spring.datasource.username=root
spring.datasource.password=tu_password
```

### 4. Ejecutar aplicación
```bash
# Opción 1: Con Maven
mvn clean spring-boot:run

# Opción 2: Compilar y ejecutar JAR
mvn clean package
java -jar target/course-0.0.1-SNAPSHOT.jar
```

### 5. Ejecutar con Docker
```bash
# Build imagen
docker build -t course-api .

# Ejecutar contenedor
docker run -d -p 8080:8080 --name course-api course-api
```

## 📡 Endpoints

### CRUD Básico
- `GET /api/courses` - Listar cursos (paginado)
- `POST /api/courses` - Crear curso
- `GET /api/courses/{id}` - Obtener curso por ID
- `PUT /api/courses/{id}` - Actualizar curso
- `DELETE /api/courses/{id}` - Eliminar curso

### Búsqueda y Filtros
- `GET /api/courses/search?name=&category=&status=` - Búsqueda avanzada
- `GET /api/courses/category/{category}` - Filtrar por categoría
- `GET /api/courses/status/{status}` - Filtrar por estado
- `GET /api/courses/duration?minHours=&maxHours=` - Rango de duración
- `GET /api/courses/count` - Contar todos los cursos
- `GET /api/courses/status/{status}/count` - Contar por estado

## 📝 Ejemplo de Uso

### Crear un curso
```bash
curl -X POST http://localhost:8080/api/courses \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Java Programming Fundamentals",
    "description": "Learn the basics of Java programming",
    "durationHours": 40,
    "category": "Programming",
    "status": "ACTIVE"
  }'
```

### Listar cursos
```bash
curl http://localhost:8080/api/courses?page=0&size=10&sortBy=name&sortDir=asc
```

## 🧪 Pruebas con Postman

Importa la colección `Course-API-Postman-Collection.json` en Postman para probar todos los endpoints.

La colección incluye:
- ✅ Operaciones CRUD completas
- ✅ Casos de búsqueda y filtrado
- ✅ Manejo de errores
- ✅ Datos de prueba

## 🏗️ Arquitectura

```
src/main/java/com/espe/course/
├── CourseApplication.java          # Clase principal
├── controllers/
│   └── CourseController.java       # REST endpoints
├── dto/
│   └── CourseDTO.java             # Data Transfer Object
├── exceptions/
│   ├── GlobalExceptionHandler.java # Manejo de excepciones
│   └── ResourceNotFoundException.java
├── models_entities/
│   └── Course.java                # Entidad JPA
├── repositories/
│   └── CourseRepository.java      # JpaRepository
└── services/
    ├── CourseService.java         # Interfaz servicio
    └── CourseServiceImpl.java     # Implementación
```

## 🐳 Docker

### Build
```bash
docker build -t course-api:latest .
```

### Run
```bash
docker run -d \
  -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/coursedb \
  --name course-api course-api:latest
```

## 📊 Validaciones

### Reglas de Validación
- **name**: Requerido, 3-200 caracteres
- **description**: Máximo 1000 caracteres
- **durationHours**: Requerido, 1-500 horas
- **category**: Requerido, 2-100 caracteres
- **status**: Requerido, debe ser ACTIVE, INACTIVE o PENDING

## 🛡️ Manejo de Errores

La API retorna códigos de estado HTTP apropiados:
- `200 OK` - Operación exitosa
- `201 Created` - Recurso creado
- `204 No Content` - Recurso eliminado
- `400 Bad Request` - Error de validación
- `404 Not Found` - Recurso no encontrado
- `500 Internal Server Error` - Error del servidor

## 📈 Performance

- **Startup time**: ~8 segundos
- **Memory usage**: ~256MB (heap)
- **Image size**: ~150MB (Docker)
- **Response time**: < 150ms promedio

## 🔧 Configuración

### Application Properties
```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/coursedb
spring.datasource.username=root
spring.datasource.password=
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## 📝 Documentación

- [Informe Técnico Completo](INFORME_TECNICO.md)
- [Colección Postman](Course-API-Postman-Collection.json)

## 🤝 Contribución

1. Fork el proyecto
2. Crear feature branch (`git checkout -b feature/amazing-feature`)
3. Commit cambios (`git commit -m 'Add amazing feature'`)
4. Push al branch (`git push origin feature/amazing-feature`)
5. Abrir Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT.

---

**Desarrollado por**: ESPE Development Team  
**Versión**: 0.0.1-SNAPSHOT  
**Fecha**: 28 de Noviembre de 2025
