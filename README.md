# API de Gestión de Pólizas

API REST para la gestión de pólizas de arrendamiento de inmuebles, desarrollada con Spring Boot 3 y Java 21.

---

## Tecnologías



| Java  21 
| Spring Boot 3.5.x
| Maven | 3.x  Gestor de dependencias 
| H2 Database  En memoria  Base de datos 
| Lombok  Latest  Reducción de código boilerplate 
| Swagger / OpenAPI 2.5.0  Documentación y prueba de endpoints 

---

## Dependencias principales (pom.xml)

```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
        <scope>runtime</scope>
    </dependency>
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>
    <dependency>
        <groupId>org.springdoc</groupId>
        <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
        <version>2.5.0</version>
    </dependency>
</dependencies>
```

---

## Estructura del proyecto

src/main/java/com/gestionpolizas/apipolizas/
├── config/
│   ├── ApiException.java
│   ├── ApiKeyFilter.java
│   └── GlobalExceptionHandler.java
├── controllers/
│   ├── PolizaController.java
│   ├── RiesgoController.java
│   └── CoreMockController.java
├── dtos/
│   ├── PolizaResponseDTO.java
│   ├── RiesgoResponseDTO.java
│   ├── RenovarPolizaDTO.java
│   ├── AgregarRiesgoDTO.java
│   └── EventoDTO.java
├── exceptions/
│   ├── NotFoundException.java
│   └── BusinessException.java
├── mappers/
│   └── PolizaMapper.java
├── models/
│   ├── BaseDomainEntity.java
│   ├── Poliza.java
│   ├── Riesgo.java
│   ├── TipoPoliza.java
│   ├── EstadoPoliza.java
│   └── EstadoRiesgo.java
├── repositories/
│   ├── IPolizaRepository.java
│   └── IRiesgoRepository.java
└── services/
├── Interfaces/
│   ├── IPolizaService.java
│   └── IRiesgoService.java
├── PolizaServiceImpl.java
└── RiesgoServiceImpl.java

## Arquitectura por capas

Request

ApiKeyFilter         → Valida header x-api-key

Controller           → Recibe request, retorna DTOs

ServiceImpl          → Lógica de negocio y validaciones

Repository           → Acceso a base de datos (JPA)

H2 Database          → Base de datos en memoria

## Ejecutar Proyecto 


./mvnw spring-boot:run

Utilizando IDE de desarrollo eclipse o Intellij

## seguridad
Todos los endpoints requieren el header:
x-api-key: 123456
Sin este header la API retorna 401 Unauthorized.

## Reglas de negocio

- Una póliza individual solo puede tener 1 riesgo
- No se puede renovar una póliza cancelada
- La cancelación de una póliza cancela Todos sus riesgos
- Solo se pueden agregar riesgos a pólizas de tipo COLECTIVA
- La renovación incrementa canon y prima según el IPC

---

## Respuesta de error estándar

```json
{
    "status": 404,
    "mensaje": "Póliza no encontrada con id: 5",
    "timestamp": "2026-05-18T10:30:00"
}

```
Clases apiException para generar una respuesta de error especifica con status mensaje y hora-fecha del error. con la clase globalexceptionhandler se crea las excepciones de manera global dejando 
la ejecucion en el servicio, y dejando limpio los controladores de cualquier configuracion extra

--|config
    |----- ApiException
    |----- GlobalExceptionHandler


## Consola H2

URL:      http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:polizasdb
Usuario:  sa
Password: (vacío)

## Swagger 

http://localhost:8080/swagger-ui/index.html


