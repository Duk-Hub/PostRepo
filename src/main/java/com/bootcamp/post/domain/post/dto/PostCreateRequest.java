package com.bootcamp.post.domain.post.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PostCreateRequest(

        @NotBlank(message = "제목을 입력하세요")
        @Size(max = 50, message = "제목은 50글자 이내여야 합니다.")
        String title,

        @NotBlank(message = "작성자를 입력하세요")
        @Size(max = 20, message = "작성자는 20글자 이내여야합니다.")
        String author,

        @NotBlank(message = "내용을 입력하세요")
        String content
) {
}
