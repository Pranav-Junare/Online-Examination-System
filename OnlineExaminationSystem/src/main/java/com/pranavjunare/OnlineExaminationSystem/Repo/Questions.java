package com.pranavjunare.OnlineExaminationSystem.Repo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@RequiredArgsConstructor
//@NoArgsConstructor
public class Questions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long questionId;

    @Column(nullable = false)
    private String questionPassage;

    @Column(nullable = false)
    private String questionOptionA;
    @Column(nullable = false)
    private String questionOptionB;
    @Column(nullable = false)
    private String questionOptionC;
    @Column(nullable = false)
    private String questionOptionD;

    @Column(nullable = false)
    private char questionAnswer;

}
