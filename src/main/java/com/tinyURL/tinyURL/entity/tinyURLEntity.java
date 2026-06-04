package com.tinyURL.tinyURL.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "urls")
public class tinyURLEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String longURL;
    @Column(unique = true)
    private String shortCode;
    private LocalDateTime created_at;
    public tinyURLEntity() {

    }
    public tinyURLEntity(Long Id, String longURL, String shortURL, LocalDateTime created_at){
        this.Id = Id;
        this.longURL = longURL;
        this.shortCode = shortCode;
        this.created_at = created_at;
    }
    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        this.Id = id;
    }

    public String getLongURL() {
        return longURL;
    }
    public void setLongURL(String longURL) {
        this.longURL = longURL;
    }


    public String getShortCode() {
        return shortCode;
    }
    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

}
