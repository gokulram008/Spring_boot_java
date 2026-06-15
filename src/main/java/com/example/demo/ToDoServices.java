package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;

import com.example.demo.modules.Todo;

@Service
public class ToDoServices {

    @Autowired
    private ToDoRepository todorepo;

    public Todo createTodo(Todo todo) {
        return todorepo.save(todo);
    }

    public Todo getTodoById(Long eid) {
        return todorepo.findById(eid)
                .orElseThrow(() -> new RuntimeException("To do list Not found"));
    }

    public List<Todo> getalltodo() {
        return todorepo.findAll();
    }

    public Page<Todo> pagetodo(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return todorepo.findAll(pageable);
    }

    public void printtodo() {
        System.out.println("Todo Service Running");
    }
}