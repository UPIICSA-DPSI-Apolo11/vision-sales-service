# Servicio Asesor de Ventas - SIGCAO

## Descripción

Microservicio Spring Boot para la gestión completa del módulo de **Asesor de Ventas** en el sistema SIGCAO. Este servicio proporciona APIs REST para la administración de:

- ✅ Gestión de Sujetos (Pacientes, Asesores, Técnicos)
- ✅ Catálogo de Productos
- ✅ Control de Inventario
- ✅ Registro de Ventas
- ✅ Órdenes de Trabajo del Taller
- ✅ Gestión de Pagos y Transacciones
- ✅ Auditoría de cambios

## Tecnología

| Componente | Versión |
|-----------|---------|
| Java | 17 |
| Spring Boot | 3.5.13 |
| MySQL | 8.0+ |
| Maven | 3.8+ |
| Spring Data JPA | 3.5.13 |
| Swagger/OpenAPI 3 | 2.0.4 |

## Estructura del Proyecto

```
src/main/java/upiicsa/dev/serviciovendedor/
├── config/                    # Configuraciones (Security, OpenAPI)
├── controller/                # Controladores REST
├── dto/                       # Data Transfer Objects
├── entity/                    # Entidades JPA (15 tablas)
├── repository/                # Repositorios JPA (15 repos)
├── service/                   # Interfaces de servicios
├── service/impl/              # Implementaciones de servicios
└── ServicioVendedorApplication.java
```

## Entidades del Sistema

1. **Cat_Estatus** - Catálogo de estados
2. **Cat_Roles** - Catálogo de roles
3. **Cat_Sucursales** - Sucursales
4. **Sujeto** - Personas (pacientes, asesores, técnicos)
5. **Perfil_Laboral** - Perfil laboral de sujetos
6. **Credenciales** - Credenciales de acceso
7. **Contacto** - Información de contacto
8. **Cat_Productos** - Catálogo de productos
9. **Inventario** - Control de inventario
10. **Movimientos_Inventario** - Historial de movimientos
11. **Venta_Encabezado** - Encabezado de ventas
12. **Venta_Detalle** - Detalles de ventas
13. **Pago_Transaccion** - Transacciones de pago
14. **Orden_Trabajo** - Órdenes de trabajo del taller
15. **Log_Auditoria** - Auditoría del sistema

## Configuración

### Conexión a Base de Datos

Archivo: `src/main/resources/application.yaml`

```yaml
spring:
  datasource:
    url: jdbc:mysql://oversrox.duckdns.org:3306/SIGCAO
    username: rox_test159
    password: "Rox_test159$"
  
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: true
```

### Puerto y Contexto

- **Puerto**: 8081
- **Contexto**: `/api/limbo`
- **URL Base**: `http://localhost:8081/api/limbo`

## Endpoints Principales

### Integración LIMBO (Asesor de Ventas)
```
GET    /api/limbo/asesores-disponibles           - Lista asesores con estado DISPONIBLE
POST   /api/limbo/asignar-asesor                 - Asigna primer asesor disponible
GET    /api/limbo/examen-paciente/{idPaciente}   - Consulta resumen comercial del paciente
POST   /api/limbo/actualizar-estado-asesor       - Cambia estado (DISPONIBLE/OCUPADO/etc.)
GET    /api/limbo/health                         - Health check del módulo
```

### Sujetos
```
POST   /api/limbo/sujetos              - Crear sujeto
GET    /api/limbo/sujetos              - Obtener todos
GET    /api/limbo/sujetos/{id}         - Obtener por ID
PUT    /api/limbo/sujetos/{id}         - Actualizar
DELETE /api/limbo/sujetos/{id}         - Eliminar
```

### Productos
```
POST   /api/limbo/productos            - Crear producto
GET    /api/limbo/productos            - Obtener catálogo
GET    /api/limbo/productos/{id}       - Obtener por ID
GET    /api/limbo/productos/categoria/{cat} - Por categoría
PUT    /api/limbo/productos/{id}       - Actualizar
DELETE /api/limbo/productos/{id}       - Eliminar
```

### Ventas
```
POST   /api/limbo/ventas               - Crear venta
GET    /api/limbo/ventas               - Obtener todas
GET    /api/limbo/ventas/{id}          - Obtener por ID
GET    /api/limbo/ventas/paciente/{id} - Ventas por paciente
GET    /api/limbo/ventas/asesor/{id}   - Ventas por asesor
GET    /api/limbo/ventas/estado/{est}  - Ventas por estado de pago
PUT    /api/limbo/ventas/{id}          - Actualizar
DELETE /api/limbo/ventas/{id}          - Eliminar
```

### Inventario
```
POST   /api/limbo/inventario           - Crear registro
GET    /api/limbo/inventario           - Obtener inventario
GET    /api/limbo/inventario/{id}      - Obtener por ID
GET    /api/limbo/inventario/producto/{id} - Por producto
GET    /api/limbo/inventario/bajo-stock   - Productos bajo stock
PUT    /api/limbo/inventario/{id}      - Actualizar
DELETE /api/limbo/inventario/{id}      - Eliminar
```

### Órdenes de Trabajo ⭐ (IMPORTANTE)
```
POST   /api/limbo/ordenes-trabajo      - Crear orden (Estado = PENDIENTE)
GET    /api/limbo/ordenes-trabajo      - Obtener todas
GET    /api/limbo/ordenes-trabajo/{id} - Obtener por ID
GET    /api/limbo/ordenes-trabajo/estado/PENDIENTE - Órdenes pendientes
GET    /api/limbo/ordenes-trabajo/venta/{id} - Órdenes de una venta
PUT    /api/limbo/ordenes-trabajo/{id} - Actualizar
DELETE /api/limbo/ordenes-trabajo/{id} - Eliminar
```

## Detalle: Órdenes de Trabajo

⭐ **Información crítica para el módulo de Técnico de Taller:**

Cuando se crea una nueva orden de trabajo en el campo `Estado_Taller`, **se establece automáticamente como "PENDIENTE"** en el servicio:

```java
// En OrdenTrabajoServiceImpl.crear()
orden.setEstadoTaller("PENDIENTE");
```

Esto permite que el módulo de Técnico de Taller pueda hacer consultas fáciles como:
```
GET /api/limbo/ordenes-trabajo/estado/PENDIENTE
```

Para obtener todas las órdenes que están esperando ser procesadas.

## Documentación Swagger/OpenAPI

- **URL**: `http://localhost:8081/api/limbo/swagger-ui.html`
- **JSON**: `http://localhost:8081/api/limbo/v3/api-docs`
- **YAML**: Ver archivo `swagger/servicio-vendedor-openapi.v1.yaml`

## Compilación y Ejecución

### Compilar
```bash
mvn clean compile
```

### Empaquetar
```bash
mvn clean package
```

### Ejecutar
```bash
mvn spring-boot:run
```

O directamente desde JAR:
```bash
java -jar target/ServicioVendedor-0.0.1-SNAPSHOT.jar
```

## DTOs Utilizados

### SujetoRequestDTO / SujetoResponseDTO
```json
{
  "nombre": "Juan",
  "apellido_paterno": "Pérez",
  "apellido_materno": "García",
  "curp": "PEGJ900101HDFXXX00",
  "fecha_nacimiento": "1990-01-01",
  "genero": "M",
  "id_estatus": 1
}
```

### VentaRequestDTO / VentaResponseDTO
```json
{
  "id_sujeto_paciente": 1,
  "id_sujeto_asesor": 2,
  "id_asignacion": null,
  "total_venta": 5000.00,
  "monto_pagado": 2500.00,
  "estado_pago": "ANTICIPO"
}
```

### OrdenTrabajoRequestDTO / OrdenTrabajoResponseDTO
```json
{
  "id_venta": 1,
  "id_examen": 100,
  "id_tecnico": 3,
  "prioridad": 1,
  "comentarios": "Montura de precisión requerida"
}
```

Respuesta:
```json
{
  "id_orden": 1,
  "id_venta": 1,
  "id_examen": 100,
  "id_tecnico": 3,
  "estado_taller": "PENDIENTE",
  "prioridad": 1,
  "comentarios": "Montura de precisión requerida",
  "fecha_creacion": "2024-05-20T10:30:00"
}
```

## Gestión de Errores

Todos los endpoints devuelven códigos HTTP estándar:

| Código | Significado |
|--------|-------------|
| 200 | Operación exitosa |
| 201 | Recurso creado |
| 204 | Recurso eliminado |
| 400 | Solicitud inválida |
| 404 | Recurso no encontrado |
| 500 | Error del servidor |

## Integración con Otros Módulos

Este servicio está diseñado para integrarse con:

- **vision-optometry-service**: Para consultar información de exámenes y asignaciones
- **Módulo de Técnico de Taller**: Para gestionar órdenes de trabajo (buscar por `estado_taller = PENDIENTE`)
- **Módulo de Reportes**: Para analizar datos de ventas

## Notas Importantes

1. ✅ Las órdenes de trabajo se crean con estado **"PENDIENTE"** por defecto
2. ✅ El campo `Estado_Taller` es de tipo `VARCHAR(20)` para facilitar futuras extensiones
3. ✅ Toda la auditoría se registra en `Log_Auditoria`
4. ✅ El sistema soporta múltiples sucursales
5. ✅ La gestión de inventario permite rastrear bajo stock

## Autor

Desarrollado por: **Equipo UPIICSA**

Fecha: Mayo 2024

## Licencia

Apache License 2.0

