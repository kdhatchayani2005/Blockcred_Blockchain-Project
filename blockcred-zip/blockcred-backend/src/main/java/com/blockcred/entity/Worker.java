package com.blockcred.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Worker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String workerId; // e.g. WID-2024-KR-7842

    private String fullName;
    
    @Column(unique = true)
    private String phone;
    
    @Column(unique = true)
    private String email;
    
    private String password; // hashed password for normal login

    private String trade;
    private String city;
    private String language;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String faceData; // Base64 of the face for visual / mock matching

    private String oauthProvider; // "google" or "github"
    private String oauthProviderId;
}
