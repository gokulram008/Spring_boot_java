package com.example.demo;

import java.util.List;
import lombok.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.modules.Todo;

@RestController

@RequestMapping("/home1")
@slf4j
public class ToDoController {

    @Autowired
    private ToDoServices todoservice;

    @GetMapping("mass")
    public String Gettodos() {
        todoservice.printtodo();
        return "This is to do";
    }
    log.info("Important message");

    @GetMapping("get")
    public String getTodo() {
        return "ToDo list is done";
    }

    // @GetMapping("/{id}")
    // public String getTodoByID(@PathVariable int id) {
    //     return "I get this string id " + id;
    // }

    // @GetMapping("/")
    // public String getTodoByIDparam(@RequestParam int id) {
    //     return "I get this string id " + id;
    // }

    @GetMapping("/create")
    public String createuser(
            @RequestParam String name,
            @RequestParam String pass) {
        return "This is the username " + name + " Password " + pass;
    }

    @PostMapping("/create1")
    public ResponseEntity<Todo> createUser(@RequestBody Todo todo) {
        try {
            Todo savedTodo = todoservice.createTodo(todo);

            return new ResponseEntity<>(
                    savedTodo,
                    HttpStatus.CREATED);

        } catch (Exception e) {
            return new ResponseEntity<>(
                    null,
                    HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/{eid}")
    public ResponseEntity<Todo> searchId(@PathVariable Long eid) {

        try {
            return new ResponseEntity<>(
                    todoservice.getTodoById(eid),
                    HttpStatus.OK);

        } catch (RuntimeException e) {

            return new ResponseEntity<>(
                    null,
                    HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/page")
    public ResponseEntity<Page<Todo>> gettodopage(
            @RequestParam int page,
            @RequestParam int size) {

        return new ResponseEntity<>(
                todoservice.pagetodo(page, size),
                HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<Todo>> displayall() {
        return new ResponseEntity<>(
                todoservice.getalltodo(),
                HttpStatus.OK);
    }

    @PostMapping("/post")
    public String postUser(@RequestBody String body) {
        return body;
    }

    @PutMapping("/{a}")
    public String namePut(@PathVariable String a) {
        return "This is put request in the page " + a;
    }

    @DeleteMapping("/delete")
    public String Deletename() {
        return "This is the deleted message";
    }
}