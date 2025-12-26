# M4-A1 – Refactoring con Principios SOLID (Spring Boot)

## Descripción general

Sistema de gestión de órdenes desarrollado con Spring Boot, creado como resolución práctica de la actividad **M4-A1 – Refactoring with SOLID Principles**, correspondiente al módulo *Fundamentos y Arquitectura – Design Principles and Patterns*.

El objetivo principal es demostrar la aplicación correcta de los principios **SOLID** sobre un dominio simple, evitando dependencias innecesarias como bases de datos o frameworks adicionales, y enfocándose exclusivamente en el diseño y la arquitectura del código.

---

## Contexto de la actividad

El enunciado plantea un sistema heredado con los siguientes problemas:

- Una clase monolítica que concentra múltiples responsabilidades
- Uso de condicionales por tipo (`if / else`) para procesar órdenes
- Interfaces grandes que obligan a implementar métodos innecesarios
- Dependencia directa de implementaciones concretas (por ejemplo, MySQL)
- Subclases que rompen el principio de sustitución lanzando excepciones

Este proyecto representa la versión refactorizada de dicho sistema, aplicando principios SOLID para lograr un diseño mantenible, extensible y testeable.

Esta estructura refleja una separación clara entre:

    -Dominio
    -Servicios de aplicación
    -Infraestructura
    -Controladores


Principios SOLID aplicados

SRP – Single Responsibility Principle

    Cada clase tiene una única responsabilidad bien definida

    Las órdenes encapsulan su propio comportamiento

    El repositorio solo se encarga de la persistencia

    El servicio de notificación solo notifica

    El gestor de órdenes orquesta el flujo del caso de uso

OCP – Open/Closed Principle

    El sistema es extensible sin modificar código existente.

    Para agregar un nuevo tipo de orden, basta con crear una nueva clase que implemente la interfaz Orden.

    No se utilizan condicionales basados en tipos.

LSP – Liskov Substitution Principle

    Todas las implementaciones de Orden pueden ser utilizadas de forma intercambiable sin lanzar excepciones inesperadas ni alterar el comportamiento del sistema.

ISP – Interface Segregation Principle

    Las interfaces son pequeñas y específicas

    Orden define solo el comportamiento necesario para el dominio

    RepositorioOrdenes solo expone la operación de guardado

    ServicioNotificacion solo define la notificación

    Ninguna clase implementa métodos que no necesita.

DIP – Dependency Inversion Principle

    El sistema depende de abstracciones y no de implementaciones concretas

    El gestor depende de interfaces (RepositorioOrdenes, ServicioNotificacion)

    Las implementaciones concretas se inyectan mediante Spring Boot

    Esto permite reemplazar fácilmente componentes sin modificar el código existente.

---

## Estructura del proyecto

```text
src/main/java/com/m4a1/activity
├── ActivityApplication.java
│
├── controller
│   ├── HelloController.java
│   └── OrdenController.java
│
├── dominio
│   ├── Orden.java
│   ├── OrdenEstandar.java
│   └── OrdenSoloLectura.java
│ 
├── dto
│   └── InfoAplicacion.java
│ 
├── notificacion
│   ├── ServicioNotificacion.java
│   └── ServicioEmailNotificacion.java
│
├── repositorio
│   ├── RepositorioOrdenes.java
│   └── RepositorioOrdenesMemoria.java
│
└── servicio
    └── GestorOrdenes.java
