package com.telusko.quizapp.service;

import com.telusko.quizapp.dao.QuestionDao;
import com.telusko.quizapp.dao.QuizDao;
import com.telusko.quizapp.model.Question;
import com.telusko.quizapp.model.QuestionWrappper;
import com.telusko.quizapp.model.Quiz;
import com.telusko.quizapp.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizServices {

    @Autowired
    QuizDao QuizDao;
    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        List<Question> questions = questionDao.findRandomQuestionsByCategory(category, numQ);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        QuizDao.save(quiz);


        return new ResponseEntity<>("Sucess", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrappper>> getQuizQuestions(Integer id) {
        Optional<Quiz> quiz = QuizDao.findById(id);
        System.out.println("test"+quiz);

        if (quiz.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.CREATED);
        }
        List<Question> questionsFromDB = Optional.ofNullable(quiz.get().getQuestions())
                .orElse(new ArrayList<>());
        List<QuestionWrappper> questionForUser = new ArrayList<>();
        for (Question q : questionsFromDB) {
            QuestionWrappper qw = new QuestionWrappper(q.getId(), q.getQuestionTitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
            questionForUser.add(qw);
        }

        return new ResponseEntity<>(questionForUser, HttpStatus.OK);
    }
}
//    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
//        Quiz quiz = QuizDao.findById(id).get();
//        List<Question> questions=quiz.getQuestions();
//        int right=0;
//        for(Response response : responses) {
//        //    if (response.getRespones().equals(questions.get(i).getRightAnwser))
//      //          right++;
//            //i++;
//      //  }
//    }
//
//}
