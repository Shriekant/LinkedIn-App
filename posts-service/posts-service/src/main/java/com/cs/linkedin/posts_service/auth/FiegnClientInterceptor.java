package com.cs.linkedin.posts_service.auth;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.stereotype.Component;

/**
 * Author: Shrikant Kundur
 * Created on: 19-04-2026 at 14:48
 * Description: [Write description here]
 */
@Component
public class FiegnClientInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate requestTemplate) {

        Long userId = UserContextHolder.getCurrentUserId();

        if(userId != null)
        {
            requestTemplate.header("X-User-Id", userId.toString());
        }

    }
}
