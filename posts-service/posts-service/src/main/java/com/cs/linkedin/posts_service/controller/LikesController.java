package com.cs.linkedin.posts_service.controller;

import com.cs.linkedin.posts_service.repository.PostLikeRepository;
import com.cs.linkedin.posts_service.service.PostLikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Author: Shrikant Kundur
 * Created on: 12-04-2026 at 22:10
 * Description: [Write description here]
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/likes")
public class LikesController {

    private final PostLikeService postLikeService;

    @PostMapping("/{postId}")
    public ResponseEntity<Void> likePost(@PathVariable Long postId)
    {
        postLikeService.likePost(postId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<Void> unlikePost(@PathVariable Long postId)
    {
        postLikeService.unlikePost(postId);
        return ResponseEntity.noContent().build();
    }

}
