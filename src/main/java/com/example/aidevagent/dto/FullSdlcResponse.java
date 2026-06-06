package com.example.aidevagent.dto;

import java.time.LocalDateTime;

public class FullSdlcResponse {

    private String task;
    private String model;
    private String requirementAnalysis;
    private String technicalDesign;
    private String code;
    private String unitTests;
    private String documentation;
    private String risks;
    private LocalDateTime generatedAt;

    public FullSdlcResponse() {
    }

    public FullSdlcResponse(
            String task,
            String model,
            String requirementAnalysis,
            String technicalDesign,
            String code,
            String unitTests,
            String documentation,
            String risks,
            LocalDateTime generatedAt
    ) {
        this.task = task;
        this.model = model;
        this.requirementAnalysis = requirementAnalysis;
        this.technicalDesign = technicalDesign;
        this.code = code;
        this.unitTests = unitTests;
        this.documentation = documentation;
        this.risks = risks;
        this.generatedAt = generatedAt;
    }

    public String getTask() {
        return task;
    }

    public String getModel() {
        return model;
    }

    public String getRequirementAnalysis() {
        return requirementAnalysis;
    }

    public String getTechnicalDesign() {
        return technicalDesign;
    }

    public String getCode() {
        return code;
    }

    public String getUnitTests() {
        return unitTests;
    }

    public String getDocumentation() {
        return documentation;
    }

    public String getRisks() {
        return risks;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }
}