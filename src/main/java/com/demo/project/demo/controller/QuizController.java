//package com.demo.project.demo.controller;
//
//import com.demo.project.demo.service.QuizService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.Map;
//
//@RestController
//@RequestMapping("/career-quiz")
//public class QuizController {
//
//    private final QuizService quizService;
//
//    @Autowired
//    public QuizController(QuizService quizService) {
//        this.quizService = quizService;
//    }
//
//    // Start a new quiz
//    @PostMapping("/start")
//    public String startQuiz(@RequestBody Map<String, String> request) {
//        String careerField = request.get("career_field");
//        if (careerField == null || careerField.isBlank()) {
//            return "Error: 'career_field' is required";
//        }
//        return quizService.startQuiz(careerField);
//    }
//
//    // Submit an answer for a question
//    @PostMapping("/answer")
//    public String answerQuestion(@RequestBody Map<String, String> request) {
//        String token = request.get("token");
//        String answer = request.get("answer");
//
//        if (token == null || token.isBlank() || answer == null || answer.isBlank()) {
//            return "Error: 'token' and 'answer' are required";
//        }
//
//        return quizService.answerQuestion(token, answer);
//    }
//}
