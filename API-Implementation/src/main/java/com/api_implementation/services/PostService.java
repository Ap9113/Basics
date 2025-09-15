package com.api_implementation.services;


import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.api_implementation.model.Post;


@Service
public class PostService {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String BASE_URL = "https://jsonplaceholder.typicode.com/posts";

    // GET all posts
    public Post[] getAllPosts() {
        return restTemplate.getForObject(BASE_URL, Post[].class);
    }

    // GET single post
    public Post getPostById(Long id) {
        return restTemplate.getForObject(BASE_URL + "/" + id, Post.class);
    }

    // POST new post
    public Post createPost(Post post) {
        return restTemplate.postForObject(BASE_URL, post, Post.class);
    }

    // PUT update post
    public void updatePost(Long id, Post post) {
        restTemplate.put(BASE_URL + "/" + id, post);
    }

    // DELETE post
    public void deletePost(Long id) {
        restTemplate.delete(BASE_URL + "/" + id);
    }
}
