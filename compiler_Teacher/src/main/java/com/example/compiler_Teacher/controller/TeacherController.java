package com.example.compiler_Teacher.controller;

import com.example.compiler_Teacher.entity.Code_Entity;
import com.example.compiler_Teacher.service.CodingQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teacher")
public class TeacherController {

    @Autowired
    private CodingQuestionService codingQuestionService;

    @PostMapping("/create_question")
    public ResponseEntity<?> createQuestion(@RequestBody Code_Entity codeEntity){
        return  new ResponseEntity<>(codingQuestionService.saveQuestion(codeEntity),
                HttpStatus.CREATED);
    }
    @GetMapping("/questions")
    public ResponseEntity<?> getQuestion(){
        return new ResponseEntity<>(codingQuestionService.getQuestion(),HttpStatus.OK);
    }
}
