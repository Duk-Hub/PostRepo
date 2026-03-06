package com.bootcamp.post.domain.post.dto;

public record SearchCond(
        SearchType searchType,
        String keyword
) {
}
