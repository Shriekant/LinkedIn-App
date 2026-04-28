package com.cs.linkedin.posts_service.controller;

import com.cs.linkedin.posts_service.auth.UserContextHolder;
import com.cs.linkedin.posts_service.dto.PostCreateRequestDto;
import com.cs.linkedin.posts_service.dto.PostDto;
import com.cs.linkedin.posts_service.service.PostService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Author: Shrikant Kundur
 * Created on: 12-04-2026 at 16:04
 * Description: [Write description here]
 */

@RestController
@RequestMapping("/core")
@RequiredArgsConstructor
public class PostsController {


    private final PostService postService;

    @PostMapping
    public ResponseEntity<PostDto> createPost(@RequestBody PostCreateRequestDto postDto, HttpServletRequest request)
    {

            PostDto createdPost = postService.createPost(postDto);
            return new ResponseEntity<>(createdPost, HttpStatus.CREATED);
    }

    @GetMapping("/{postId}")
    public ResponseEntity<PostDto> getPost(@PathVariable Long postId)
    {

        Long userId = UserContextHolder.getCurrentUserId();
        System.out.println("UserId from Context Holder" +userId);
        PostDto dto =postService.getPostById(postId);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/users/{userId}/allPosts")
    public ResponseEntity<List<PostDto>> getAllPostOfUser(@PathVariable ("userId") Long userId)
    {
        List<PostDto> postDto =postService.getAllPostsOfUser(userId);
        return ResponseEntity.ok(postDto);
    }

}
