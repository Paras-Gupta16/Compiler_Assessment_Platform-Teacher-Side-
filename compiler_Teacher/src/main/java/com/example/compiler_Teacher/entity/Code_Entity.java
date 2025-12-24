package com.example.compiler_Teacher.entity;

import java.util.List;

import jakarta.persistence.Entity;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Entity
@Document(collection = "coding_questions")
public class Code_Entity {
    @Id
    private String id;

    private String title;
    private String description;
    private String difficulty;
    private List<String> tags;
    private List<String> allowedLanguages;

    private List<TestCase_Model> simpleTest;
    private List<TestCase_Model> hiddenTest;

    private Long timeLimit;

    public List<String> getCode() {
        return code;
    }

    public void setCode(List<String> code) {
        this.code = code;
    }

    private List<String> code;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public List<String> getAllowedLanguages() {
        return allowedLanguages;
    }

    public void setAllowedLanguages(List<String> allowedLanguages) {
        this.allowedLanguages = allowedLanguages;
    }

    public List<TestCase_Model> getSimpleTest() {
        return simpleTest;
    }

    public void setSimpleTest(List<TestCase_Model> simpleTest) {
        this.simpleTest = simpleTest;
    }

    public List<TestCase_Model> getHiddenTest() {
        return hiddenTest;
    }

    public void setHiddenTest(List<TestCase_Model> hiddenTest) {
        this.hiddenTest = hiddenTest;
    }

    public Long getTimeLimit() {
        return timeLimit;
    }

    public void setTimeLimit(Long timeLimit) {
        this.timeLimit = timeLimit;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
    }

    private String createdBy;
    private Long createdAt;

}
