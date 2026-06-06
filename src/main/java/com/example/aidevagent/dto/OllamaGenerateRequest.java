package com.example.aidevagent.dto;

import java.util.Map;

public class OllamaGenerateRequest {

    private String model;
    private String prompt;
    private Boolean stream;
    private Map<String, Object> options;

    public OllamaGenerateRequest() {
    }

    public OllamaGenerateRequest(String model, String prompt, Boolean stream, Map<String, Object> options) {
        this.model = model;
        this.prompt = prompt;
        this.stream = stream;
        this.options = options;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    public Boolean getStream() {
        return stream;
    }

    public void setStream(Boolean stream) {
        this.stream = stream;
    }

    public Map<String, Object> getOptions() {
        return options;
    }

    public void setOptions(Map<String, Object> options) {
        this.options = options;
    }
}
