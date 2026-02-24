package com.leaguestats.api.dto;

import java.util.UUID;

/**
 * DTO para representar a un Summoner hacia el exterior (API).
 * Es una versión simplificada de nuestra entidad para no exponer 
 * detalles internos innecesarios.
 */
public class SummonerDTO {

    private UUID id;
    private String puuid;
    private String gameName;
    private String tagLine;
    private Long summonerLevel;
    private Integer profileIconId;

    public SummonerDTO() {
    }

    // Getters y Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getPuuid() {
        return puuid;
    }

    public void setPuuid(String puuid) {
        this.puuid = puuid;
    }

    public String getGameName() {
        return gameName;
    }

    public void setGameName(String gameName) {
        this.gameName = gameName;
    }

    public String getTagLine() {
        return tagLine;
    }

    public void setTagLine(String tagLine) {
        this.tagLine = tagLine;
    }

    public Long getSummonerLevel() {
        return summonerLevel;
    }

    public void setSummonerLevel(Long summonerLevel) {
        this.summonerLevel = summonerLevel;
    }

    public Integer getProfileIconId() {
        return profileIconId;
    }

    public void setProfileIconId(Integer profileIconId) {
        this.profileIconId = profileIconId;
    }
}
