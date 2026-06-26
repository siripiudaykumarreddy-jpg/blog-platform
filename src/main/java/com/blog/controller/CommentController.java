package com.blog.controller;

import com.blog.entity.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comments")
@CrossOrigin("*")
public class CommentController {

    @Autowired
    private CommentService service;

    @PostMapping
    public Comment save(@RequestBody Comment comment) {

        return service.save(comment);

    }

}