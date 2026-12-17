package com.pranavjunare.OnlineExaminationSystem.DataSeeder;

import com.pranavjunare.OnlineExaminationSystem.Repo.QuestionRepo;
import com.pranavjunare.OnlineExaminationSystem.Repo.Questions;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class QuestionSeeder implements CommandLineRunner {

    private final QuestionRepo questionRepo;

    @Override
    public void run(String @NonNull ... args) throws Exception {
        if(questionRepo.count()==0){
            List<Questions> question = List.of(
                    new Questions(null, "Question 1", "A", "B", "C", "D", 'A'),
                    new Questions(null, "Question 2", "A", "B", "C", "D", 'B'),
                    new Questions(null, "Question 3", "A", "B", "C", "D", 'C'),
                    new Questions(null, "Question 4", "A", "B", "C", "D", 'D'),
                    new Questions(null, "Question 5", "A", "B", "C", "D", 'A'),
                    new Questions(null, "Question 6", "A", "B", "C", "D", 'C'),
                    new Questions(null, "Question 7", "A", "B", "C", "D", 'B')
            );

            questionRepo.saveAll(question);
        }
    }
}
