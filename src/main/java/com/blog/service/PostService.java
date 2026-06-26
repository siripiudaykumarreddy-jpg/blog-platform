package com.blog.service;

import com.blog.entity.Post;
import com.blog.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    @Autowired
    private PostRepository repository;

    public Post save(Post post) {
        return repository.save(post);
    }

    public List<Post> getAll() {
        return repository.findAll();
    }

    public Post update(Long id, Post newPost) {

        Post post = repository.findById(id).orElse(null);

        if (post != null) {
            post.setTitle(newPost.getTitle());
            post.setContent(newPost.getContent());
            return repository.save(post);
        }

        return null;
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}