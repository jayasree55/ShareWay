package com.shareway.controller;

import com.shareway.dto.CommuteRequest;
import com.shareway.entity.Commute;
import com.shareway.service.CommuteService;
import com.shareway.service.MatchingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/commutes")
public class CommuteController {

    @Autowired
    private CommuteService commuteService;

    @Autowired
    private MatchingService matchingService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CommuteRequest request) {
        try {
            Commute commute = commuteService.createCommute(request);
            return ResponseEntity.ok(commute);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    public List<Commute> getAll() {
        return commuteService.getAllCommutes();
    }

    @GetMapping("/user/{userId}")
    public List<Commute> getUserCommutes(@PathVariable Long userId) {
        return commuteService.getUserCommutes(userId);
    }

    @GetMapping("/{commuteId}/matches")
    public ResponseEntity<?> getMatches(@PathVariable Long commuteId) {
        try {
            List<Commute> matches = matchingService.findMatches(commuteId);
            return ResponseEntity.ok(matches);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
