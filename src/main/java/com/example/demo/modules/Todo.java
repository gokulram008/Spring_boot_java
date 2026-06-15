package com.example.demo.modules;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
// import jakarta.validation.constraints.NotBlank;
// import jakarta.validation.constraints.NotNull;
@Entity
public class Todo {

    @Id
    @GeneratedValue
    // @NotBlank
    // @NotNull
    private Long id;

    private String title;
    private String description;
    private Boolean isComplete;

    public Todo() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public Boolean getIsComplete() {
        return isComplete;
    }

    public void setIsComplete(Boolean isComplete) {
        this.isComplete = isComplete;
    }
}