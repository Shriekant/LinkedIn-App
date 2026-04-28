package com.cs.linkedin.posts_service.repository;

import com.cs.linkedin.posts_service.entity.PostLike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * Author: Shrikant Kundur
 * Created on: 12-04-2026 at 22:13
 * Description: [Write description here]
 */
@Repository
public interface PostLikeRepository extends JpaRepository<PostLike, Long> {

    boolean existsByUserIdAndPostId(Long userid, Long postId);

    @Transactional
    void deleteByUserIdAndPostId(long userId, Long postId);
}
