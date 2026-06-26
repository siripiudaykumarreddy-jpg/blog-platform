package com.blog.controller;

import com.blog.entity.Post;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
@CrossOrigin("*")
public class PostController {

    @Autowired
    private PostService service;

    @PostMapping
    public Post create(@RequestBody Post post) {
        return service.save(post);
    }

    @GetMapping
    public List<Post> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public Post update(@PathVariable Long id,
                       @RequestBody Post post) {

        return service.update(id, post);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {

        service.delete(id);

        return "Deleted Successfully";
    }
}