package org.example.microservices_quiz.Service;

import org.example.microservices_quiz.Model.Question;
import org.example.microservices_quiz.Model.Quiz;
import org.example.microservices_quiz.Repo.QuestionRepo;
import org.example.microservices_quiz.Repo.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService {
    @Autowired
    QuizRepo quizrepo;

    @Autowired
    QuestionRepo questionrepo;

    public ResponseEntity<String> createQuiz(String category, int noOfquestions, String title) {
        List<Question> questions=questionrepo.findRandomQuestionsByCategory(category,noOfquestions);
        Quiz quiz=new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizrepo.save(quiz);
        return new ResponseEntity<>("Quiz created", HttpStatus.CREATED);
    }


}
