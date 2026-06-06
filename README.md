# ai-dev-agent

Agente IA local para apoyar tareas del ciclo de vida de desarrollo de software usando Java, Spring Boot y Ollama.

## Objetivo

Automatizar tareas del SDLC:

- Análisis de requerimientos
- Generación de código base
- Generación de pruebas unitarias
- Análisis de logs
- Documentación técnica
- Identificación de riesgos técnicos

## Valor de negocio

Este proyecto demuestra cómo integrar IA en el ciclo de vida de desarrollo para reducir tiempo de análisis, documentación, generación inicial de código y soporte técnico.

## Limitaciones

La salida generada por IA debe ser revisada por un desarrollador antes de integrarse a producción.

## Próximas mejoras
- Agente rápido /full-sdlc-fast
- Roles especializados:
- Architect Agent
- Java Developer Agent
- QA Agent
- DevOps Agent
- Security Agent
- Frontend Angular
- Integración con GitHub
- Revisión automática de Pull Requests
- Despliegue en OpenShift

## Stack

- Java 21
- Spring Boot 3
- Maven
- Ollama
- Modelo recomendado: qwen2.5-coder:1.5b
- JUnit 5
- Mockito

## Arquitectura

```text
Postman / Frontend
        |
        v
Spring Boot API
        |
        v
AI Agent Service
        |
        v
Ollama Local LLM

## Funcionalidades

- Analizar requerimientos técnicos
- Generar código Java/Spring Boot
- Generar pruebas unitarias
- Analizar logs de error
- Generar documentación técnica

## Requisitos

- Java 21
- Maven 3.9+
- Ollama instalado

## Instalar modelo IA

```bash
ollama pull qwen2.5-coder:7b
```

También puedes usar:

```bash
ollama pull deepseek-coder:6.7b
```

Si cambias de modelo, actualiza `src/main/resources/application.yml`.

## Ejecutar Ollama

```bash
ollama serve
```

## Ejecutar proyecto

```bash
mvn clean spring-boot:run
```

## Endpoints
```bash
POST /api/agent/analyze-requirement
POST /api/agent/generate-code
POST /api/agent/generate-tests
POST /api/agent/analyze-log
POST /api/agent/generate-doc
POST /api/agent/full-sdlc
```

### Analizar requerimiento

```bash
curl --location 'http://localhost:8080/api/agent/analyze-requirement' \
--header 'Content-Type: application/json' \
--data '{
  "input": "Crear un endpoint que reciba una region y consulte en Oracle el campo REGIONPARAMETROVALOR de la tabla C_REGIONPARAMETRO donde REGIONPARAMETROID = SD_ACERCA",
  "context": "Proyecto Java 21, Spring Boot, Oracle y JdbcTemplate"
}'
```

### Generar código

```bash
curl --location 'http://localhost:8080/api/agent/generate-code' \
--header 'Content-Type: application/json' \
--data '{
  "input": "Crear endpoint POST /api/region/acerca que reciba region y consulte C_REGIONPARAMETRO usando JdbcTemplate",
  "context": "Usar controller, service, repository, DTOs y manejo de errores"
}'
```

### Generar pruebas

```bash
curl --location 'http://localhost:8080/api/agent/generate-tests' \
--header 'Content-Type: application/json' \
--data '{
  "input": "Service que consulta un valor por region desde RegionParametroRepository",
  "context": "Usar JUnit 5 y Mockito"
}'
```

### Analizar log

```bash
curl --location 'http://localhost:8080/api/agent/analyze-log' \
--header 'Content-Type: application/json' \
--data '{
  "input": "ORA-01017 invalid username/password; logon denied. Pod restarted in OpenShift.",
  "context": "Microservicio Spring Boot desplegado en OpenShift con secretos de base de datos"
}'
```

### Generar documentación

```bash
curl --location 'http://localhost:8080/api/agent/generate-doc' \
--header 'Content-Type: application/json' \
--data '{
  "input": "Endpoint POST /api/region/acerca que consulta mensaje informativo por region",
  "context": "Documentar para equipo backend y QA"
}'
```
