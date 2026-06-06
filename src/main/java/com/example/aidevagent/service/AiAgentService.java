package com.example.aidevagent.service;

import com.example.aidevagent.dto.AgentRequest;
import com.example.aidevagent.dto.AgentResponse;
import com.example.aidevagent.dto.FullSdlcResponse;
import com.example.aidevagent.prompt.PromptTemplates;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class AiAgentService {

    private final OllamaService ollamaService;

    public AiAgentService(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }

    public FullSdlcResponse fullSdlc(String input) {

        String requirementAnalysis = ollamaService.generate("""
                Actúa como Architect Agent.
                
                Responde únicamente JSON válido.
                
                Formato obligatorio:
                
                {
                 "objective":"",
                 "components":[],
                 "validations":[],
                 "businessRules":[]
                }
                
                No uses markdown.
                No expliques.
                
                Requerimiento:
                %s
                """.formatted(input));

        String technicalDesign = ollamaService.generate("""
                Actúa como Software Architect.
                Diseña una solución técnica para este requerimiento.
                Responde breve.
                Incluye arquitectura por capas, clases necesarias, endpoint, query, errores y flujo.
                
                Requerimiento:
                %s
                """.formatted(input));

        String code = ollamaService.generate("""
                Actúa como Java Developer Agent.
                
                Responde únicamente JSON.
                
                Formato:
                
                [
                 {
                  "file":"",
                  "description":"",
                  "content":""
                 }
                ]
                
                No uses markdown.
                
                Generar:
                Controller
                Service
                Repository
                
                %s
                """.formatted(input));

        String unitTests = ollamaService.generate("""
                Actúa como QA Automation Engineer.
                Genera pruebas unitarias con JUnit 5 y Mockito.
                Responde únicamente con código.
                Incluye prueba exitosa, dato no encontrado y error técnico.
                
                Requerimiento:
                %s
                """.formatted(input));

        String documentation = ollamaService.generate("""
                Actúa como Technical Writer.
                Genera documentación técnica breve.
                Usa Java 21 y Spring Boot 3.x.
                No inventes versiones específicas.
                Incluye:
                - objetivo
                - endpoint
                - request JSON
                - response JSON
                - flujo Controller -> Service -> Repository -> Oracle
                - manejo de errores
                - criterios de aceptación
        
                Requerimiento:
                %s
                """.formatted(input));

        String risks = ollamaService.generate("""
                Actúa como Security and DevOps Agent.
                Identifica máximo 8 riesgos técnicos.
                No inventes tecnologías.
                Incluye recomendaciones sobre:
                - secrets
                - logs
                - variables de entorno
                - errores de base de datos
                - pruebas
                - CI/CD
                - despliegue en contenedores
        
                Requerimiento:
                %s
                """.formatted(input));

        return new FullSdlcResponse(
                "FULL_SDLC",
                ollamaService.getModel(),
                requirementAnalysis,
                technicalDesign,
                code,
                unitTests,
                documentation,
                risks,
                LocalDateTime.now()
        );
    }

    public AgentResponse analyzeRequirement(AgentRequest request) {
        String prompt = PromptTemplates.analyzeRequirement(request.getInput(), request.getContext());
        String result = ollamaService.generate(prompt);
        return new AgentResponse("ANALYZE_REQUIREMENT", ollamaService.getModel(), result);
    }

    public AgentResponse generateCode(AgentRequest request) {
        String prompt = PromptTemplates.generateCode(request.getInput(), request.getContext());
        String result = ollamaService.generate(prompt);
        return new AgentResponse("GENERATE_CODE", ollamaService.getModel(), result);
    }

    public AgentResponse generateTests(AgentRequest request) {
        String prompt = PromptTemplates.generateTests(request.getInput(), request.getContext());
        String result = ollamaService.generate(prompt);
        return new AgentResponse("GENERATE_TESTS", ollamaService.getModel(), result);
    }

    public AgentResponse analyzeLog(AgentRequest request) {
        String prompt = PromptTemplates.analyzeLog(request.getInput(), request.getContext());
        String result = ollamaService.generate(prompt);
        return new AgentResponse("ANALYZE_LOG", ollamaService.getModel(), result);
    }

    public AgentResponse generateDocumentation(AgentRequest request) {
        String prompt = PromptTemplates.generateDocumentation(request.getInput(), request.getContext());
        String result = ollamaService.generate(prompt);
        return new AgentResponse("GENERATE_DOCUMENTATION", ollamaService.getModel(), result);
    }
}
