package com.karan.airesumeanalyzer.controller;

import com.karan.airesumeanalyzer.dto.ResumeRequestDTO;
import com.karan.airesumeanalyzer.dto.ResumeResponseDTO;
import com.karan.airesumeanalyzer.service.ResumeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @PostMapping("/analyze")
    public ResumeResponseDTO analyzeResume(@Valid @RequestBody ResumeRequestDTO request) {
        return resumeService.analyzeResume(request);
    }
}