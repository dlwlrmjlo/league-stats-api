package com.leaguestats.api.entity;

import jakarta.persistence.*;
import java.util.UUID;

/**
 * Entidad que representa a un jugador (Summoner) en nuestra base de datos.
 * La anotación @Entity le dice a JPA que esta clase debe guardarse en una
 * tabla.
 */
@Entity
@Table(name = "summoners")
public class Summoner {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String puuid;

    @Column(nullable = false)
    private String gameName;

    @Column(nullable = false)
    private String tagLine;

    private Long summonerLevel;

    private Integer profileIconId;

    // Constructor vacío (Obligatorio para JPA)
    public Summoner() {
    }

    // Constructor con campos (Útil para crear nuevos registros)
    public Summoner(String puuid, String gameName, String tagLine, Long summonerLevel, Integer profileIconId) {
        this.puuid = puuid;
        this.gameName = gameName;
        this.tagLine = tagLine;
        this.summonerLevel = summonerLevel;
        this.profileIconId = profileIconId;
    }

    // --- TODO: TU TURNO ---
    // Implementa aquí los Getters y Setters para cada campo.
    // Un "Getter" sirve para obtener el valor (ej: public UUID getId() { return id;
    // })
    // Un "Setter" sirve para asignar un valor (ej: public void setId(UUID id) {
    // this.id = id; })
    public UUID getId(){
        return this.id;
    }
    public void setId(UUID id){
        this.id = id;
    }
    public String getPuuid(){
        return this.puuid;
    }
    public void setPuuid(String puuid){
        this.puuid = puuid;
    }
    public String getGameName(){
        return this.gameName;
    }
    public void setGameName(String gameName){
        this.gameName = gameName;
    }
    public String getTagLine(){
        return this.tagLine;
    }
    public void setTagLine(String tagLine){
        this.tagLine = tagLine;
    }
    public Long getSummonerLevel(){
        return this.summonerLevel;
    }
    public void setSummonerLevel(Long summonerLevel){
        this.summonerLevel = summonerLevel;
    }
    public Integer getProfileIconId(){
        return this.profileIconId;
    }
    public void setProfileIconId(Integer profileIconId){
        this.profileIconId = profileIconId;
    }

}
