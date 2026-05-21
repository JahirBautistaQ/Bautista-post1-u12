# Bautista-post1-u12
Actividad Post-Contenido 1 / Unidad 12

# Sistema de Gestión de Pedidos con Patrones de Diseño

Proyecto desarrollado con Spring Boot para demostrar la integración de múltiples patrones de diseño y buenas prácticas de arquitectura en una aplicación REST.

## Tecnologías Utilizadas

- Java 17
- Spring Boot 3.5.14
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- JUnit 5
- Mockito
- JaCoCo
- SonarQube

---

# Objetivo del Proyecto

Implementar un sistema de procesamiento de pedidos aplicando patrones de diseño para reducir acoplamiento, mejorar mantenibilidad y facilitar escalabilidad.

---

# Patrones Implementados

## 1. Strategy

Permite encapsular diferentes algoritmos de procesamiento de pedidos.

### Implementaciones

- ProcesadorEstandar
- ProcesadorExpress
- ProcesadorInternacional

Cada procesador calcula el costo final del pedido según el tipo seleccionado.

---

## 2. Factory

La clase `ProcesadorPedidoFactory` selecciona dinámicamente la estrategia adecuada utilizando inyección automática de Spring.

### Beneficios

- Eliminación de condicionales complejos
- Fácil extensión
- Bajo acoplamiento

---

## 3. Observer

Se implementó mediante eventos de Spring.

### Evento

```java
PedidoProcesadoEvent
Listeners
NotificacionEmail
NotificacionLog

Los listeners reaccionan automáticamente cuando un pedido es procesado.

4. Facade

La clase FachadaPedidos simplifica la comunicación entre el controlador REST y la lógica interna del sistema.

Responsabilidades
Procesar pedidos
Guardar pedidos
Publicar eventos
Buscar pedidos
Arquitectura del Proyecto
Controller REST
       |
       v
FachadaPedidos (Facade)
       |
       v
ProcesadorPedidoFactory (Factory)
       |
       v
Procesadores (Strategy)
       |
       v
Repositorio + Eventos (Observer)
Endpoints REST
Crear Pedido
POST /api/pedidos
Body
{
  "subtotal": 100,
  "tipo": "INTERNACIONAL"
}
Respuesta
{
  "id": 1,
  "subtotal": 100.0,
  "costo": 175.0,
  "tipo": "INTERNACIONAL",
  "estado": "PROCESADO"
}
Ejecutar el Proyecto
Compilar
mvn clean package
Ejecutar
mvn spring-boot:run
Base de Datos H2
Consola H2
http://localhost:8080/h2-console
Configuración
JDBC URL: jdbc:h2:mem:pedidosdb
User: sa
Password:
Pruebas
Ejecutar pruebas
mvn test
Análisis con SonarQube
Ejecutar análisis
mvn clean verify sonar:sonar \
-Dsonar.token=TU_TOKEN
Dashboard
http://localhost:9000
Métricas Esperadas
Reducción de complejidad ciclomática
Eliminación de condicionales extensos
Bajo acoplamiento
Mayor mantenibilidad
Cobertura de pruebas con JaCoCo

Evidencia
![alt text](image.png)

Autor

Jahir Bautista
Ingeniería de Sistemas
2026