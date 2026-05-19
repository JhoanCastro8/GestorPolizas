# API Gestión de Pólizas

API REST desarrollada en Java 21 y Spring Boot para la gestión de pólizas y riesgos, implementando reglas de negocio, integración mock con CORE y persistencia en Oracle.

---

# Tecnologías Utilizadas

- Java 21
- Spring Boot 3
- Spring Data JPA
- Oracle Database 19c
- Maven
- Swagger OpenAPI
- Lombok

---

# Arquitectura

La solución fue desarrollada bajo arquitectura por capas:

- Controller
- Service
- Repository
- Entity
- DTO
- Exception Handler
- Security Filter

Esto permite mantener desacoplamiento, mantenibilidad y escalabilidad del sistema.

---

# Base de Datos Oracle

## Usuario utilizado

```sql
CREATE USER POLIZAS_APP IDENTIFIED BY admin;

GRANT CONNECT, RESOURCE TO POLIZAS_APP;
```

---

## Configuración utilizada

```yaml
spring:
  datasource:
    url: jdbc:oracle:thin:@localhost:1521/orcl
    username: POLIZAS_APP
    password: admin
    driver-class-name: oracle.jdbc.OracleDriver
```

---

# Ejecución Proyecto

## Compilar

```bash
mvn clean install
```

## Ejecutar

```bash
mvn spring-boot:run
```

---

# Swagger

Documentación disponible en:

```text
http://localhost:8080/swagger-ui/index.html
```

---

# Seguridad

Todas las APIs requieren el siguiente header:

```http
x-api-key: 123456
```

---

# Endpoints Disponibles

## Pólizas

### Listar pólizas

```http
GET /polizas
```

Parámetros:

- tipo
- estado

Ejemplo:

```http
GET /polizas?tipo=COLECTIVA&estado=ACTIVA
```

---

### Obtener riesgos póliza

```http
GET /polizas/{id}/riesgos
```

---

### Renovar póliza

```http
POST /polizas/{id}/renovar
```

Reglas:

- Incrementa canon según IPC
- Recalcula prima
- Cambia estado a RENOVADA

---

### Cancelar póliza

```http
POST /polizas/{id}/cancelar
```

Reglas:

- Cancela póliza
- Cancela riesgos asociados

---

### Agregar riesgo

```http
POST /polizas/{id}/riesgos
```

Body:

```json
{
  "descripcion": "Daño eléctrico"
}
```

---

## Riesgos

### Cancelar riesgo

```http
POST /riesgos/{id}/cancelar
```

---

## CORE Mock

### Registrar evento CORE

```http
POST /core-mock/evento
```

Body:

```json
{
  "evento": "ACTUALIZACION",
  "polizaId": 1
}
```

---

# Reglas de Negocio Implementadas

- Una póliza individual solo puede tener un riesgo
- No se puede renovar una póliza cancelada
- Cancelar una póliza cancela todos sus riesgos
- Agregar riesgo valida tipo de póliza
- Todas las operaciones registran evento CORE

---

# Observabilidad

La aplicación implementa logs para:

- Renovación pólizas
- Cancelación pólizas
- Gestión riesgos
- Integración CORE
- Manejo global excepciones

---

# Autor
Jhoan Castro
