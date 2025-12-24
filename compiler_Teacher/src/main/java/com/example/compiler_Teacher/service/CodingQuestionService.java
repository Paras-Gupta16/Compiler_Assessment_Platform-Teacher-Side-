package com.example.compiler_Teacher.service;

import java.util.List;

import com.example.compiler_Teacher.entity.Code_Entity;
import com.example.compiler_Teacher.repository.Coding_Question_Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CodingQuestionService {

    @Autowired
    private Coding_Question_Repo repository;

    public CodingQuestionService(Coding_Question_Repo repository) {
        this.repository = repository;
    }

    public String saveQuestion(Code_Entity codeEntity){
        codeEntity.setCreatedAt(System.currentTimeMillis());
        repository.save(codeEntity);
        return "Question saved Successfully";
    }
    public List<Code_Entity> getQuestion(){
        return repository.findAll();
    }


}
