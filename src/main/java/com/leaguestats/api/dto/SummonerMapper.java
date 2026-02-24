package com.leaguestats.api.dto;

import com.leaguestats.api.entity.Summoner;
import org.mapstruct.Mapper;

/**
 * Mapper que automatiza la conversión entre Summoner (Entidad) y SummonerDTO.
 */
@Mapper(componentModel = "spring")
public interface SummonerMapper {

    // --- TODO: TU TURNO ---
    // Agrega aquí los dos métodos de conversión:
    // 1. Uno que reciba un 'Summoner' y devuelva un 'SummonerDTO'
    // 2. Uno que reciba un 'SummonerDTO' y devuelva un 'Summoner'
    SummonerDTO toDto(Summoner summoner);
    Summoner toEntity(SummonerDTO summonerDTO);
    
}
