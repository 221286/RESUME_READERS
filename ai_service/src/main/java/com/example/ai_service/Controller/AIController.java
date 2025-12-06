package com.example.ai_service.Controller;

import com.example.ai_service.dto.AnalysisResponse;
import com.example.ai_service.dto.ResumeRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ai")
public class AIController {
    @GetMapping("/health")
    public String health(){
        return "AI service is up";
    }
    @PostMapping("/analyze")
    public AnalysisResponse analyze(@RequestBody ResumeRequest resumeText){
        return AnalysisResponse.builder()
                .summary("AI summary of: " + resumeText.getText())
                .score(85)
                .strengths(List.of("Java", "Spring Boot", "Microservices"))
                .improvements(List.of("Add AWS", "Add Kafka"))
                .build();

    }
}
