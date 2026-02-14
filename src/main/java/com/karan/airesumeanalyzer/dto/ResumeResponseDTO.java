package com.karan.airesumeanalyzer.dto;

public class ResumeResponseDTO {

    private String candidateName;
    private String email;
    private int matchPercentage;
    private String feedback;

    public ResumeResponseDTO(String candidateName, String email, int matchPercentage, String feedback) {
        this.candidateName = candidateName;
        this.email = email;
        this.matchPercentage = matchPercentage;
        this.feedback = feedback;
    }

    // Getters

    public String getCandidateName() {
        return candidateName;
    }

    public String getEmail() {
        return email;
    }

    public int getMatchPercentage() {
        return matchPercentage;
    }

    public String getFeedback() {
        return feedback;
    }
}