package com.demo.project.demo.controller;

import com.demo.project.demo.dto.LoginRequest;
import com.demo.project.demo.entity.Student;
import com.demo.project.demo.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/login")
    public ResponseEntity<Map<String,Object>> login(@RequestBody LoginRequest request, HttpSession session) {
        boolean success = studentService.login(request);
        Map<String,Object> res = new HashMap<>();

        if(!success) {
            res.put("success", false);
            res.put("message", "Invalid email or password!");
            return ResponseEntity.badRequest().body(res);
        }

        Student student = studentService.findByEmail(request.getEmail());
        session.setAttribute("studentId", student.getId());

        res.put("success", true);
        res.put("studentId", student.getId());
        res.put("redirectTo", "dashboard"); // ← tell front-end to go to dashboard
        return ResponseEntity.ok(res);
    }
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Student student) {
        try {
            Student savedStudent = studentService.register(student);
            return ResponseEntity.ok(savedStudent); // Return saved student as JSON
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


}
