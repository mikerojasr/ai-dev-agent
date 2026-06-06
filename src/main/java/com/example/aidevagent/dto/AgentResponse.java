package com.example.aidevagent.dto;

import java.time.LocalDateTime;

public class AgentResponse {

    private String task;
    private String model;
    private String result;
    private LocalDateTime generatedAt;

    public AgentResponse() {
    }

    public AgentResponse(String task, String model, String result) {
        this.task = task;
        this.model = model;
        this.result = result;
        this.generatedAt = LocalDateTime.now();
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }
}
