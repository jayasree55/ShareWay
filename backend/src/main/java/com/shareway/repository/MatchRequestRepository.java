package com.shareway.repository;

import com.shareway.entity.MatchRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatchRequestRepository extends JpaRepository<MatchRequest, Long> {
    List<MatchRequest> findByFromCommute_User_Id(Long userId);

    List<MatchRequest> findByToCommute_User_Id(Long userId);
}
