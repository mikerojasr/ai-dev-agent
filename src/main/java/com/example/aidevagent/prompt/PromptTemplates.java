package com.example.aidevagent.prompt;

public final class PromptTemplates {

    private PromptTemplates() {
    }

    public static String analyzeRequirement(String input, String context) {
        return base(context) + """
                Tarea: Analiza el siguiente requerimiento técnico.

                Debes responder en español con esta estructura:
                1. Resumen del requerimiento
                2. Suposiciones
                3. Reglas de negocio detectadas
                4. Diseño técnico propuesto
                5. Endpoints sugeridos
                6. DTOs sugeridos
                7. Querys o integraciones necesarias
                8. Criterios de aceptación
                9. Riesgos técnicos

                Requerimiento:
                %s
                """.formatted(input);
    }

    public static String generateCode(String input, String context) {
        return base(context) + """
                Tarea: Genera código Java con Spring Boot para el siguiente requerimiento.

                Reglas:
                - Usa Java 21.
                - Usa Spring Boot.
                - Separa controller, service, repository y DTOs.
                - Usa buenas prácticas de validación y manejo de errores.
                - Si hay base de datos, usa JdbcTemplate.
                - Incluye nombres de archivos y paquetes sugeridos.
                - No inventes credenciales.

                Requerimiento:
                %s
                """.formatted(input);
    }

    public static String generateTests(String input, String context) {
        return base(context) + """
                Tarea: Genera pruebas unitarias para el siguiente código o requerimiento.

                Reglas:
                - Usa JUnit 5 y Mockito.
                - Incluye casos exitosos, errores y validaciones.
                - Explica brevemente qué cubre cada prueba.

                Entrada:
                %s
                """.formatted(input);
    }

    public static String analyzeLog(String input, String context) {
        return base(context) + """
                Tarea: Analiza el siguiente log de error como si fueras un desarrollador backend senior.

                Debes responder con:
                1. Causa probable
                2. Evidencia encontrada en el log
                3. Pasos para reproducir o validar
                4. Solución recomendada
                5. Comandos útiles si aplica, por ejemplo Maven, Docker, Linux u OpenShift
                6. Prevención futura

                Log:
                %s
                """.formatted(input);
    }

    public static String generateDocumentation(String input, String context) {
        return base(context) + """
                Tarea: Genera documentación técnica clara para el siguiente código, requerimiento o endpoint.

                Debes incluir:
                1. Objetivo
                2. Alcance
                3. Flujo del proceso
                4. Contrato request/response
                5. Reglas de negocio
                6. Errores esperados
                7. Ejemplo curl

                Entrada:
                %s
                """.formatted(input);
    }

    private static String base(String context) {
        String safeContext = context == null || context.isBlank()
                ? "Sin contexto adicional."
                : context;

        return """
                Eres un agente IA especializado en desarrollo de software empresarial.
                Perfil: Java, Spring Boot, microservicios, Oracle, JDBC, pruebas unitarias, CI/CD y OpenShift.
                Responde en español, con enfoque práctico, profesional y orientado a entrevista técnica.
                Contexto adicional:
                %s

                """.formatted(safeContext);
    }
}
