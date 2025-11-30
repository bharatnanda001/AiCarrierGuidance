//package com.demo.project.demo.service;
//
//import com.demo.project.demo.dto.QuestionWrapper;
//import com.demo.project.demo.dto.Question; // <-- Add a Question DTO in your demo project
//import org.springframework.core.ParameterizedTypeReference;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//import java.util.List;
//
//@Service
//public class QuizClient {
//
//    private final RestTemplate restTemplate = new RestTemplate();
//    private final String QUIZ_SERVICE_URL = "http://localhost:8081/quiz";
//    private final String QUESTION_SERVICE_URL = "http://localhost:8081/question";
//
//    // ✅ Existing method - get quiz questions
//    public List<QuestionWrapper> getQuizQuestions(int quizId) {
//        String url = QUIZ_SERVICE_URL + "/get/" + quizId;
//        ResponseEntity<List<QuestionWrapper>> response =
//                restTemplate.exchange(url, HttpMethod.GET, null,
//                        new ParameterizedTypeReference<List<QuestionWrapper>>() {});
//        return response.getBody();
//    }
//
//    // ✅ Existing method - create quiz
//    public String createQuiz(String category, int numQ, String title) {
//        String url = QUIZ_SERVICE_URL + "/create?category=" + category +
//                "&numQ=" + numQ + "&title=" + title;
//        return restTemplate.postForObject(url, null, String.class);
//    }
//
//    // ✅ NEW METHOD - Get all questions from Quiz Platform
//    public List<Question> getAllQuestions() {
//        String url = QUESTION_SERVICE_URL + "/all";
//        ResponseEntity<List<Question>> response =
//                restTemplate.exchange(url, HttpMethod.GET, null,
//                        new ParameterizedTypeReference<List<Question>>() {});
//        return response.getBody();
//    }
//}
