package com.senati.streamflix.model;

public class DecisionResult {
    private String label;
    private String explanation;

    public DecisionResult() {
    }

    public DecisionResult(String label, String explanation) {
        this.label = label;
        this.explanation = explanation;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }
}
