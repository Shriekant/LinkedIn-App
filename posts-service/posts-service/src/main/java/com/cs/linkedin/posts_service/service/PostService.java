package com.cs.linkedin.posts_service.service;

import com.cs.linkedin.posts_service.auth.UserContextHolder;
import com.cs.linkedin.posts_service.clients.ConnectionsClient;
import com.cs.linkedin.posts_service.dto.PersonDto;
import com.cs.linkedin.posts_service.dto.PostCreateRequestDto;
import com.cs.linkedin.posts_service.dto.PostDto;
import com.cs.linkedin.posts_service.entity.Post;
import com.cs.linkedin.posts_service.event.PostCreatedEvent;
import com.cs.linkedin.posts_service.exceptions.ResourceNotFoundException;
import com.cs.linkedin.posts_service.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Author: Shrikant Kundur
 * Created on: 12-04-2026 at 18:57
 * Description: [Write description here]
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class PostService {

    private final PostRepository postRepository;
    private final ModelMapper modelMapper;
    private final ConnectionsClient connectionsClient;

    private final KafkaTemplate<Long, PostCreatedEvent> kafkaTemplate;

    public PostDto createPost(PostCreateRequestDto postDto) {

        Long userId = UserContextHolder.getCurrentUserId();
        Post post = modelMapper.map(postDto, Post.class);
        post.setUserId(userId);
        Post savedPost= postRepository.save(post);

        PostCreatedEvent postCreatedEvent = PostCreatedEvent.builder()
                .postId(savedPost.getId())
                .creatorId(userId)
                .content(savedPost.getContent())
                .build();

        kafkaTemplate.send("post-created-topic",postCreatedEvent);

        PostDto dto = modelMapper.map(savedPost, PostDto.class);
        return dto;
    }

    public PostDto getPostById(Long postId) {
        log.debug("retrieving post with Id:{}", postId);
        Post post = postRepository.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Post not found with id:" + postId));
        PostDto map = modelMapper.map(post, PostDto.class);
        return map;

    }

    public List<PostDto> getAllPostsOfUser(Long userId) {

        List<Post> byUserId = postRepository.findByUserId(userId);
        List<PostDto> postDtoList = byUserId.stream().map(element -> modelMapper.map(element, PostDto.class)).collect(Collectors.toList());
        return postDtoList;
    }
}
