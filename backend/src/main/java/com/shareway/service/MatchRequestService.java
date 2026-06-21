package com.shareway.service;

import com.shareway.entity.Commute;
import com.shareway.entity.MatchRequest;
import com.shareway.entity.RequestStatus;
import com.shareway.repository.CommuteRepository;
import com.shareway.repository.MatchRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchRequestService {

    @Autowired
    private MatchRequestRepository matchRequestRepository;

    @Autowired
    private CommuteRepository commuteRepository;

    public MatchRequest createRequest(Long fromCommuteId, Long toCommuteId) {
        Commute from = commuteRepository.findById(fromCommuteId)
                .orElseThrow(() -> new RuntimeException("Your commute was not found"));
        Commute to = commuteRepository.findById(toCommuteId)
                .orElseThrow(() -> new RuntimeException("Target commute was not found"));

        MatchRequest matchRequest = new MatchRequest();
        matchRequest.setFromCommute(from);
        matchRequest.setToCommute(to);
        return matchRequestRepository.save(matchRequest);
    }

    public MatchRequest updateStatus(Long id, RequestStatus status) {
        MatchRequest matchRequest = matchRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        matchRequest.setStatus(status);
        return matchRequestRepository.save(matchRequest);
    }

    public List<MatchRequest> getReceived(Long userId) {
        return matchRequestRepository.findByToCommute_User_Id(userId);
    }

    public List<MatchRequest> getSent(Long userId) {
        return matchRequestRepository.findByFromCommute_User_Id(userId);
    }
}
