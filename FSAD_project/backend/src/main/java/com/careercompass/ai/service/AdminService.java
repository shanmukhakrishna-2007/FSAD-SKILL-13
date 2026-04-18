package com.careercompass.ai.service;

import com.careercompass.ai.repository.ResultRepository;
import com.careercompass.ai.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final ResultRepository resultRepository;

    public Map<String, Object> getAdminStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", userRepository.count());
        
        Map<String, Double> averages = new HashMap<>();
        averages.put("Analytical", resultRepository.getAverageAnalyticalScore());
        averages.put("Creative", resultRepository.getAverageCreativeScore());
        averages.put("Technical", resultRepository.getAverageTechnicalScore());
        averages.put("Social", resultRepository.getAverageSocialScore());
        
        stats.put("averageScores", averages);
        return stats;
    }

    public Object getAllResults() {
        return resultRepository.findAll();
    }
}
