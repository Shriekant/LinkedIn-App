package com.cs.linkedin.posts_service.repository;

import com.cs.linkedin.posts_service.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Author: Shrikant Kundur
 * Created on: 12-04-2026 at 18:56
 * Description: [Write description here]
 */
@Repository
public interface PostRepository extends JpaRepository<Post, Long> {


     List<Post> findByUserId(Long userId);
}
