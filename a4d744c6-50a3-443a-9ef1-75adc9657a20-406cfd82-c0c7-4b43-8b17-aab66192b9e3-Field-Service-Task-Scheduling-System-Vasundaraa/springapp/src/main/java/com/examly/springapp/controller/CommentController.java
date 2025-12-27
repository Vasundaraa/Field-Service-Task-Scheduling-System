package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Comment;
import com.examly.springapp.service.CommentService;

@RestController
@RequestMapping
public class CommentController 
{
    private final CommentService cSer;

    public CommentController(CommentService cSer) {
        this.cSer = cSer;
    }
    @GetMapping("/api/comments/{id}")
    public ResponseEntity<String> getUserById(@PathVariable int id)
    {
        try
        {
            Comment c = cSer.getCommentByID(id);
            return ResponseEntity.status(HttpStatus.OK).body(c.toString());
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
