package com.example.resume_service.controller;

import com.example.resume_service.client.AiClient;
import com.example.resume_service.dto.AnalysisResponse;
import com.example.resume_service.dto.ResumeRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/resume")
@RequiredArgsConstructor
public class ResumeController {

    private final AiClient aiClient;

    @PostMapping("/analyze")
    public AnalysisResponse analyze(@RequestBody ResumeRequest resumeText) {
        return aiClient.analyze(resumeText);
    }

    @GetMapping("/health")
    public String health() {
        return "Resume Service is up";
    }
}
