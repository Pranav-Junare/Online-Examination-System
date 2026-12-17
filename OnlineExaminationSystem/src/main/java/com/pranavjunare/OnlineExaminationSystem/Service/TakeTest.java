package com.pranavjunare.OnlineExaminationSystem.Service;

import com.pranavjunare.OnlineExaminationSystem.Repo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TakeTest {

    private final UserRepo userRepo;
    private final QuestionRepo questionRepo;

    public String canTakeTest(String userEmail){
        User user = userRepo.findByUserEmail(userEmail);
        if(user==null)throw new IllegalArgumentException("No user found");
        boolean testTaken = user.isThisTestSolved();
        if(testTaken) throw new IllegalArgumentException("You have already taken this test");
        return "You are eligible to take the test";

    }

    public int checking(List<Character> answers, String userEmail){

        List<Questions> questions = questionRepo.findAll(Sort.by("questionId"));
        int size=0;
        int limit = Math.min(questions.size(), answers.size());

        for(int i=0;i<limit;i++){
            Character userAnswer = answers.get(i);
            char correctAns = questions.get(i).getQuestionAnswer();

            if(userAnswer!=null && Character.toUpperCase(correctAns)==Character.toUpperCase(userAnswer)){
                size++;
            }
        }

        User user = userRepo.findByUserEmail(userEmail);
        if(user==null) throw new IllegalArgumentException("User not found");
        user.setThisTestSolved(true);
        user.setLatestMarksInExamination(size);
        userRepo.save(user);

        return size;
    }
    public List<QuestionWithNoAnswer> returnQuestion(String userEmail){
        List<Questions> questions = questionRepo.findAll(Sort.by("questionId"));
        List<QuestionWithNoAnswer> questionWithNoAnswers= new ArrayList<>();
        for(Questions question : questions){
            QuestionWithNoAnswer questionWithNoAnswer = new QuestionWithNoAnswer(question.getQuestionId(),
                    question.getQuestionPassage(),
                    question.getQuestionOptionA(),
                    question.getQuestionOptionB(),
                    question.getQuestionOptionC(),
                    question.getQuestionOptionD());

            questionWithNoAnswers.add(questionWithNoAnswer);
        }
        User user = userRepo.findByUserEmail(userEmail);
        if(user==null) throw new IllegalArgumentException("User not found");
        return questionWithNoAnswers;
    }
}
