package com.bootcamp.post.domain.post.service;

import com.bootcamp.post.domain.post.dto.*;
import com.bootcamp.post.domain.post.entity.Post;
import com.bootcamp.post.domain.post.repository.PostRepository;
import com.bootcamp.post.global.exception.CustomException;
import com.bootcamp.post.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PostService {

    private final PostRepository postRepository;

    @Transactional
    public void save(PostCreateRequest request){
        Post post = new Post(
                request.title(),
                request.author(),
                request.content()
        );
        postRepository.save(post);
    }

    public Page<PostSummaryResponse> search(SearchCond cond, Pageable pageable){
        return postRepository.search(cond, pageable).map(PostSummaryResponse::from);
    }

    public PostResponse findById(Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new CustomException(ErrorCode.POST_NOT_FOUND));
        return PostResponse.from(post);
    }
}
