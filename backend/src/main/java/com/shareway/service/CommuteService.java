package com.shareway.service;

import com.shareway.dto.CommuteRequest;
import com.shareway.entity.Commute;
import com.shareway.entity.CommuteRole;
import com.shareway.entity.User;
import com.shareway.repository.CommuteRepository;
import com.shareway.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;

@Service
public class CommuteService {

    @Autowired
    private CommuteRepository commuteRepository;

    @Autowired
    private UserRepository userRepository;

    public Commute createCommute(CommuteRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Commute commute = new Commute();
        commute.setUser(user);
        commute.setRole(CommuteRole.valueOf(request.getRole().toUpperCase()));
        commute.setStartLocationName(request.getStartLocationName());
        commute.setStartLat(request.getStartLat());
        commute.setStartLng(request.getStartLng());
        commute.setEndLocationName(request.getEndLocationName());
        commute.setEndLat(request.getEndLat());
        commute.setEndLng(request.getEndLng());
        commute.setDepartureStart(LocalTime.parse(request.getDepartureStart()));
        commute.setDepartureEnd(LocalTime.parse(request.getDepartureEnd()));
        commute.setSeatsAvailable(request.getSeatsAvailable());

        return commuteRepository.save(commute);
    }

    public List<Commute> getUserCommutes(Long userId) {
        return commuteRepository.findByUserId(userId);
    }

    public List<Commute> getAllCommutes() {
        return commuteRepository.findAll();
    }
}
