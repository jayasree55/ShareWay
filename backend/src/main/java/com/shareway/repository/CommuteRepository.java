package com.shareway.repository;

import com.shareway.entity.Commute;
import com.shareway.entity.CommuteRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommuteRepository extends JpaRepository<Commute, Long> {
    List<Commute> findByUserId(Long userId);

    List<Commute> findByRoleAndIdNot(CommuteRole role, Long id);
}
