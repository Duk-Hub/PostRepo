package com.bootcamp.post.global.common;

import com.bootcamp.post.domain.post.entity.Post;
import com.bootcamp.post.domain.post.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final PostRepository postRepository;

    @Override
    public void run(String... args) throws Exception {
        for (int i = 1; i <= 22; i++){
            Post post = new Post(
                    "제목 " + i,
                    "작성자 " + i,
                    "내용 " + i
            );
            postRepository.save(post);
        }
    }
}
