package com.karan.airesumeanalyzer.service;

import com.karan.airesumeanalyzer.dto.ResumeRequestDTO;
import com.karan.airesumeanalyzer.dto.ResumeResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class ResumeService {

    public ResumeResponseDTO analyzeResume(ResumeRequestDTO request) {

        String resume = request.getResumeText().toLowerCase();
        String jobDesc = request.getJobDescription().toLowerCase();

        String[] keywords = jobDesc.split(" ");

        int matchCount = 0;

        for (String keyword : keywords) {
            if (resume.contains(keyword)) {
                matchCount++;
            }
        }

        int matchPercentage = (int) (((double) matchCount / keywords.length) * 100);

        String feedback;

        if (matchPercentage >= 70) {
            feedback = "Strong match. Resume aligns well with job description.";
        } else if (matchPercentage >= 40) {
            feedback = "Moderate match. Improve skill alignment.";
        } else {
            feedback = "Low match. Resume needs more relevant keywords.";
        }

        return new ResumeResponseDTO(
                request.getCandidateName(),
                request.getEmail(),
                matchPercentage,
                feedback
        );
    }
}