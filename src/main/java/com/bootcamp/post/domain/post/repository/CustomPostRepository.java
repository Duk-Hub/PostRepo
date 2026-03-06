package com.bootcamp.post.domain.post.repository;

import com.bootcamp.post.domain.post.dto.SearchCond;
import com.bootcamp.post.domain.post.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomPostRepository {
    Page<Post> search(SearchCond searchCond, Pageable pageable);
}
