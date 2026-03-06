package com.bootcamp.post.domain.post.dto;

import com.bootcamp.post.domain.post.entity.Post;

import java.time.LocalDateTime;

public record PostSummaryResponse(
        Long id,
        String title,
        String author,
        LocalDateTime createdAt
) {
    public static PostSummaryResponse from(Post post) {
        return new PostSummaryResponse(post.getId(), post.getTitle(), post.getAuthor(), post.getCreatedAt());
    }
}
