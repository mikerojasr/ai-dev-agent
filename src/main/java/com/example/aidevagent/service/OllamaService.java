package com.example.aidevagent.service;

import com.example.aidevagent.config.OllamaProperties;
import com.example.aidevagent.dto.OllamaGenerateRequest;
import com.example.aidevagent.dto.OllamaGenerateResponse;
import com.example.aidevagent.exception.AgentException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class OllamaService {

    private final RestClient restClient;
    private final OllamaProperties properties;

    public OllamaService(RestClient restClient, OllamaProperties properties) {
        this.restClient = restClient;
        this.properties = properties;
    }

    public String generate(String prompt) {
        try {
            OllamaGenerateRequest request = new OllamaGenerateRequest(
                    properties.getModel(),
                    prompt,
                    false,
                    Map.of(
                            "temperature", properties.getTemperature(),
                            "num_predict", 700
                    )
            );

            OllamaGenerateResponse response = restClient.post()
                    .uri(properties.getBaseUrl() + "/api/generate")
                    .body(request)
                    .retrieve()
                    .body(OllamaGenerateResponse.class);

            if (response == null || response.getResponse() == null) {
                throw new AgentException("Ollama no devolvió respuesta válida");
            }

            return clean(response.getResponse());
        } catch (Exception ex) {
            throw new AgentException("Error al invocar Ollama: " + ex.getMessage(), ex);
        }
    }
    private String clean(String value){

        return value
                .replace("```json","")
                .replace("```java","")
                .replace("```","")
                .trim();
    }
    public String getModel() {
        return properties.getModel();
    }
}
