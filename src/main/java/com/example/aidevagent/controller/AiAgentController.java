package com.example.aidevagent.controller;

import com.example.aidevagent.dto.AgentRequest;
import com.example.aidevagent.dto.AgentResponse;
import com.example.aidevagent.dto.FullSdlcResponse;
import com.example.aidevagent.service.AiAgentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/agent")
public class AiAgentController {

    private final AiAgentService aiAgentService;

    public AiAgentController(AiAgentService aiAgentService) {
        this.aiAgentService = aiAgentService;
    }

    @PostMapping("/analyze-requirement")
    public ResponseEntity<AgentResponse> analyzeRequirement(@Valid @RequestBody AgentRequest request) {
        return ResponseEntity.ok(aiAgentService.analyzeRequirement(request));
    }

    @PostMapping("/generate-code")
    public ResponseEntity<AgentResponse> generateCode(@Valid @RequestBody AgentRequest request) {
        return ResponseEntity.ok(aiAgentService.generateCode(request));
    }

    @PostMapping("/generate-tests")
    public ResponseEntity<AgentResponse> generateTests(@Valid @RequestBody AgentRequest request) {
        return ResponseEntity.ok(aiAgentService.generateTests(request));
    }

    @PostMapping("/analyze-log")
    public ResponseEntity<AgentResponse> analyzeLog(@Valid @RequestBody AgentRequest request) {
        return ResponseEntity.ok(aiAgentService.analyzeLog(request));
    }

    @PostMapping("/generate-doc")
    public ResponseEntity<AgentResponse> generateDocumentation(@Valid @RequestBody AgentRequest request) {
        return ResponseEntity.ok(aiAgentService.generateDocumentation(request));
    }

    @PostMapping("/full-sdlc")
    public ResponseEntity<FullSdlcResponse> fullSdlc(@RequestBody AgentRequest request) {
        return ResponseEntity.ok(aiAgentService.fullSdlc(request.getInput()));
    }
}
