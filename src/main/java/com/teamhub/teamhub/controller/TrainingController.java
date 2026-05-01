package com.teamhub.teamhub.controller;

import com.teamhub.teamhub.entity.Training;
import com.teamhub.teamhub.service.TrainingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/training")
public class TrainingController {

    @Autowired
    private TrainingService trainingService;

    @GetMapping("/list")
    public List<Training> list() {
        return trainingService.list();
    }

    @GetMapping("/{id}")
    public Training detail(@PathVariable Long id) {
        return trainingService.getById(id);
    }

    @PostMapping("/create")
    public Map<String, String> create(@RequestBody Training training) {
        trainingService.create(training);
        return Map.of("message", "创建成功");
    }

    @PostMapping("/{id}/signup")
    public Map<String, String> signup(
        @PathVariable Long id,
        @RequestParam Long userId,
        @RequestParam String status,
        @RequestParam(required = false) String reason
    ) {
        trainingService.signup(id, userId, status, reason);
        return Map.of("message", "报名成功");
    }

    @GetMapping("/{id}/stats")
    public Map<String, Long> stats(@PathVariable Long id) {
        return trainingService.getSignupStats(id);
    }
}