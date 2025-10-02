# LibreMas Backend API

API REST para la gestión de usuarios en la aplicación LibreMas.

## Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Spring Security**
- **PostgreSQL**
- **Maven**

## Configuración de Base de Datos

### PostgreSQL

1. Instalar PostgreSQL:
```bash
sudo apt update
sudo apt install postgresql postgresql-contrib
```

2. Crear base de datos y usuario:
```sql
sudo -u postgres psql
CREATE DATABASE libremas_db;
CREATE USER libremas_user WITH PASSWORD 'libremas_password';
GRANT ALL PRIVILEGES ON DATABASE libremas_db TO libremas_user;
\q
```

3. Configurar en `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/libremas_db
spring.datasource.username=libremas_user
spring.datasource.password=libremas_password
```

## Ejecutar la Aplicación

1. Compilar el proyecto:
```bash
mvn clean compile
```

2. Ejecutar la aplicación:
```bash
mvn spring-boot:run
```

La API estará disponible en: `http://localhost:8080/api`

## Endpoints Disponibles

### Usuarios

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/users` | Crear nuevo usuario |
| GET | `/api/users` | Obtener todos los usuarios |
| GET | `/api/users/{id}` | Obtener usuario por ID |
| GET | `/api/users/username/{username}` | Obtener usuario por username |
| GET | `/api/users/email/{email}` | Obtener usuario por email |
| GET | `/api/users/active` | Obtener usuarios activos |
| PUT | `/api/users/{id}` | Actualizar usuario |
| DELETE | `/api/users/{id}` | Eliminar usuario |
| PATCH | `/api/users/{id}/status?isActive=true/false` | Activar/Desactivar usuario |

## Ejemplo de Uso

### Crear Usuario

```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "johndoe",
    "email": "john@example.com",
    "password": "password123",
    "firstName": "John",
    "lastName": "Doe",
    "phone": "+1234567890"
  }'
```

### Respuesta

```json
{
  "success": true,
  "message": "User created successfully",
  "data": {
    "id": 1,
    "username": "johndoe",
    "email": "john@example.com",
    "firstName": "John",
    "lastName": "Doe",
    "phone": "+1234567890",
    "isActive": true,
    "isVerified": false,
    "createdAt": "2024-01-01T10:00:00",
    "updatedAt": "2024-01-01T10:00:00",
    "roles": ["ROLE_USER"]
  },
  "timestamp": "2024-01-01T10:00:00"
}
```

## Estructura del Proyecto

```
src/main/java/com/libremas/
├── config/          # Configuraciones
├── controller/      # Controladores REST
├── dto/            # Data Transfer Objects
├── entity/         # Entidades JPA
├── exception/      # Manejo de excepciones
├── repository/     # Repositorios de datos
└── service/        # Lógica de negocio
```

## Características

- ✅ Validación de datos con Bean Validation
- ✅ Encriptación de contraseñas con BCrypt
- ✅ Manejo global de excepciones
- ✅ Respuestas API estandarizadas
- ✅ CORS habilitado
- ✅ Roles de usuario
- ✅ Timestamps automáticos
- ✅ Consultas optimizadas

## Próximas Características

- [ ] Autenticación JWT
- [ ] Autorización basada en roles
- [ ] Verificación de email
- [ ] Recuperación de contraseña
- [ ] Logs de auditoría
- [ ] Tests unitarios e integración
