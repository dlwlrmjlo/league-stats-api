package com.leaguestats.api.repository;

import com.leaguestats.api.entity.Summoner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

/**
 * Esta interfaz heredará todo el poder de JpaRepository.
 * No necesitas escribir código dentro, ¡Spring se encarga de todo!
 */

@Repository
public interface SummonerRepository extends JpaRepository<Summoner, UUID> {
    
}
