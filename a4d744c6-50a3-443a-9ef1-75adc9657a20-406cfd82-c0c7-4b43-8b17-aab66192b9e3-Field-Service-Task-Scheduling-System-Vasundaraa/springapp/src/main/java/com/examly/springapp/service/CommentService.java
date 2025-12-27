package com.examly.springapp.service;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Comment;
import com.examly.springapp.repository.CommentRepository;

@Service
public class CommentService 
{
    private final CommentRepository cRepo;

    public CommentService(CommentRepository cRepo) {
        this.cRepo = cRepo;
    }
    public Comment getCommentByID(int id)
    {
        return cRepo.findById(id).orElseThrow(()-> new RuntimeException("Not found"));
    }

}
