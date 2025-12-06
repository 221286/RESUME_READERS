package com.example.resume_service.client;

import com.example.resume_service.dto.AnalysisResponse;
import com.example.resume_service.dto.ResumeRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "ai-service")
public interface AiClient {

    @PostMapping("/ai/analyze")
    AnalysisResponse analyze(@RequestBody ResumeRequest resumeText);
}
