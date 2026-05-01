package com.teamhub.teamhub.controller;

import com.teamhub.teamhub.dto.MatchCreateRequest;
import com.teamhub.teamhub.service.MatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/match")
public class MatchController {

    @Autowired
    private MatchService matchService;

    @GetMapping("/list")
    public List<?> list(@RequestParam(required = false) String gameType) {
        return matchService.list(gameType);
    }

    @GetMapping("/{id}")
    public Map<String, Object> detail(@PathVariable Long id) {
        return matchService.getDetail(id);
    }

    @PostMapping("/create")
    public Map<String, String> create(@RequestBody MatchCreateRequest req) {
        matchService.create(req);
        return Map.of("message", "创建成功");
    }

    @PutMapping("/{id}/status")
    public Map<String, String> updateStatus(@PathVariable Long id, @RequestParam String status) {
        matchService.updateStatus(id, status);
        return Map.of("message", "更新成功");
    }
}