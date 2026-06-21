package com.shareway.controller;

import com.shareway.dto.MatchRequestCreateRequest;
import com.shareway.entity.MatchRequest;
import com.shareway.entity.RequestStatus;
import com.shareway.service.MatchRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/match-requests")
public class MatchRequestController {

    @Autowired
    private MatchRequestService matchRequestService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody MatchRequestCreateRequest request) {
        try {
            MatchRequest created = matchRequestService.createRequest(
                    request.getFromCommuteId(), request.getToCommuteId());
            return ResponseEntity.ok(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}/accept")
    public ResponseEntity<?> accept(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(matchRequestService.updateStatus(id, RequestStatus.ACCEPTED));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<?> reject(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(matchRequestService.updateStatus(id, RequestStatus.REJECTED));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/received/{userId}")
    public List<MatchRequest> received(@PathVariable Long userId) {
        return matchRequestService.getReceived(userId);
    }

    @GetMapping("/sent/{userId}")
    public List<MatchRequest> sent(@PathVariable Long userId) {
        return matchRequestService.getSent(userId);
    }
}
