package com.pranavjunare.OnlineExaminationSystem.Repo;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false, unique = true)
    private String userName;

    @Column(nullable = false, unique = true)
    private String userEmail;
    @Column(nullable = false)
    private String userPassword;
    private Integer latestMarksInExamination;

    @Column(nullable = false )
    private boolean thisTestSolved = false;
}
