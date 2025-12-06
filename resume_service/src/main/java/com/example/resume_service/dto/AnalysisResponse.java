package com.example.resume_service.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnalysisResponse {
    private String summary;
    private int score;
    private List<String> strengths;
    private List<String> improvements;
}
