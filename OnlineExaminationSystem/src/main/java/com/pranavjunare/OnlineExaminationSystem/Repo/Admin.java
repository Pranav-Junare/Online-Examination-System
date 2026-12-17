package com.pranavjunare.OnlineExaminationSystem.Repo;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long adminId;

    @Column(nullable = false, unique = true)
    private String adminName;

    private String adminEmail;
    private String adminPassword;

}
