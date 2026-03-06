package com.bootcamp.post.domain.post.dto;

import com.bootcamp.post.domain.post.entity.Post;

import java.time.LocalDateTime;

public record PostResponse(
        String title,
        String author,
        String content,
        LocalDateTime createdAt
) {
    public static PostResponse from(Post post) {
        return new PostResponse(post.getTitle(), post.getAuthor(), post.getContent(), post.getCreatedAt());
    }
}
