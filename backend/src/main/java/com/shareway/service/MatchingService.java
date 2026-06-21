package com.shareway.service;

import com.shareway.entity.Commute;
import com.shareway.entity.CommuteRole;
import com.shareway.repository.CommuteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MatchingService {

    // Two commutes are considered "nearby" if both their start points and end
    // points are within this radius of each other.
    private static final double RADIUS_KM = 5.0;
    private static final double EARTH_RADIUS_KM = 6371.0;

    @Autowired
    private CommuteRepository commuteRepository;

    public List<Commute> findMatches(Long commuteId) {
        Commute target = commuteRepository.findById(commuteId)
                .orElseThrow(() -> new RuntimeException("Commute not found"));

        // A driver matches with riders, and a rider matches with drivers.
        CommuteRole oppositeRole = target.getRole() == CommuteRole.DRIVER
                ? CommuteRole.RIDER
                : CommuteRole.DRIVER;

        List<Commute> candidates = commuteRepository.findByRoleAndIdNot(oppositeRole, target.getId());

        return candidates.stream()
                .filter(c -> isNearby(target, c))
                .filter(c -> timeOverlaps(target, c))
                .collect(Collectors.toList());
    }

    private boolean isNearby(Commute a, Commute b) {
        double startDistance = haversineKm(a.getStartLat(), a.getStartLng(), b.getStartLat(), b.getStartLng());
        double endDistance = haversineKm(a.getEndLat(), a.getEndLng(), b.getEndLat(), b.getEndLng());
        return startDistance <= RADIUS_KM && endDistance <= RADIUS_KM;
    }

    private boolean timeOverlaps(Commute a, Commute b) {
        // Two time ranges [aStart, aEnd] and [bStart, bEnd] overlap when
        // aStart <= bEnd AND bStart <= aEnd.
        return !a.getDepartureStart().isAfter(b.getDepartureEnd())
                && !b.getDepartureStart().isAfter(a.getDepartureEnd());
    }

    private double haversineKm(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS_KM * c;
    }
}
