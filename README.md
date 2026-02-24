# League-Stats API 🎮

## 🚀 Objetivo del Proyecto
Este proyecto es una API Backend (BFF - Backend For Frontend) construida con **Spring Boot 3.4** y **Java 21/25**. Su misión principal es servir como puente entre la API oficial de **Riot Games** y un cliente de frontend, permitiendo extraer, transformar y persistir datos de partidas de League of Legends para realizar análisis de rendimiento y evitar el "tilt".

Este repositorio también sirve como un **entorno de aprendizaje** para dominar el desarrollo de microservicios, la arquitectura de capas (N-Layers) y la integración de APIs externas de forma profesional.

## 🛠️ Stack Tecnológico
- **Java 21/25**: Aprovechando las últimas características del lenguaje.
- **Spring Boot 3.4**: Framework principal para el backend.
- **Spring Data JPA**: Gestión simplificada de la base de datos.
- **H2 Database**: Base de datos en memoria para desarrollo rápido.
- **PostgreSQL**: Preparado para persistencia en producción.
- **WebClient (Spring WebFlux)**: Para consumo reactivo y eficiente de la API de Riot.
- **MapStruct**: Mapeo automático entre Entidades y DTOs.
- **Maven Wrapper**: Para asegurar que el proyecto compile en cualquier máquina sin instalaciones previas.

## 🏗️ Arquitectura
El proyecto sigue una arquitectura de capas limpia para separar responsabilidades:
- `controller`: Puntos de entrada de la API (REST).
- `service`: Lógica de negocio y procesamiento de datos.
- `repository`: Acceso a datos y persistencia.
- `entity`: Modelos de base de datos.
- `dto`: Objetos de transferencia de datos.
- `integration`: Clientes para servicios externos (Riot API).
- `exception`: Manejo global de errores.

## ⚙️ Configuración Inicial
Para compilar el proyecto y verificar que todo esté en orden, ejecuta:
```bash
./mvnw clean compile
```

## 📝 Notas de Desarrollo
> [!NOTE]
> Dado que estamos utilizando versiones muy recientes de Java (v25), hemos optado por no incluir **Lombok** debido a incompatibilidades temporales, priorizando la estabilidad y el aprendizaje del lenguaje puro (getters, setters y constructores manuales).
