package com.gelmaa.redactiva.gvoley.repositories;

import com.gelmaa.redactiva.gvoley.entities.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamRepository extends JpaRepository<Team, Integer> {
}
