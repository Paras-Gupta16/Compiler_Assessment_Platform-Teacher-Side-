package com.example.compiler_Teacher.repository;

import com.example.compiler_Teacher.entity.Code_Entity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Coding_Question_Repo extends MongoRepository<Code_Entity,String> {
}
