//package com.demo.project.demo.controller;
//
//import com.demo.project.demo.dto.Question;
//import com.demo.project.demo.service.QuizClient;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/advisor/quiz")
//public class QuizIntegrationController {
//
//    @Autowired
//    private QuizClient quizClient;
//
//    @GetMapping("/questions")
//    public List<Question> getAllQuestions() {
//        return quizClient.getAllQuestions();
//    }
//}
