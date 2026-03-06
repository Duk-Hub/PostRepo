package com.bootcamp.post.domain.post.controller;

import com.bootcamp.post.domain.post.dto.PostCreateRequest;
import com.bootcamp.post.domain.post.dto.SearchCond;
import com.bootcamp.post.domain.post.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/post")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping
    public String posts(
            @ModelAttribute("searchCond") SearchCond cond,
            @PageableDefault(size = 10) Pageable pageable,
            Model model) {
        model.addAttribute("searchCond", cond);
        model.addAttribute("page", postService.search(cond,pageable));
        return "post/list";
    }

    @GetMapping("/new")
    public String newPostForm(@ModelAttribute("request") PostCreateRequest request){
        return "post/postForm";
    }

    @PostMapping("/new")
    public String newPost(@ModelAttribute("request") @Valid PostCreateRequest request, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "post/postForm";
        }
        postService.save(request);
        return "redirect:/post";
    }

    @GetMapping("/{postId}")
    public String post(@PathVariable Long postId, Model model){
        model.addAttribute("post",postService.findById(postId));
        return "post/detail";
    }
}
