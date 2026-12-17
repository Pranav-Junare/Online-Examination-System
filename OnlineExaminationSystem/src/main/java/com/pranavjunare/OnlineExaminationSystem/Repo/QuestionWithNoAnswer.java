package com.pranavjunare.OnlineExaminationSystem.Repo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Data
@AllArgsConstructor
public class QuestionWithNoAnswer {
    @Id
    private Long questionId;
    private String questionParagraph;
    private String questionOptionA;
    private String questionOptionB;
    private String questionOptionC;
    private String questionOptionD;
}