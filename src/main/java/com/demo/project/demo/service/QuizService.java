//package com.demo.project.demo.service;
//
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@Service
//public class QuizService {
//
//    private final RestTemplate restTemplate;
//    private final String PYTHON_API_BASE = "http://127.0.0.1:8000"; // Python API URL
//
//    public QuizService(RestTemplate restTemplate) {
//        this.restTemplate = restTemplate;
//    }
//
//    // Start a quiz
//    public String startQuiz(String careerField) {
//        Map<String, String> request = new HashMap<>();
//        request.put("career_field", careerField);
//
//        return restTemplate.postForObject(
//                PYTHON_API_BASE + "/start",
//                request,
//                String.class
//        );
//    }
//
//    // Answer a question
//    public String answerQuestion(String token, String answer) {
//        Map<String, String> request = new HashMap<>();
//        request.put("token", token);
//        request.put("answer", answer);
//
//        return restTemplate.postForObject(
//                PYTHON_API_BASE + "/answer",
//                request,
//                String.class
//        );
//    }
//}
