package com.cs.linkedin.notification_service.auth;

/**
 * Author: Shrikant Kundur
 * Created on: 19-04-2026 at 13:14
 * Description: [Write description here]
 */
public class UserContextHolder {

    private static final ThreadLocal<Long> currentUserId = new ThreadLocal<>();

    public static Long getCurrentUserId()
    {
        return currentUserId.get();
    }

    public static void setCurrentUserId(Long userId)
    {
        currentUserId.set(userId);
    }

    public static void clear()
    {
        currentUserId.remove();
    }
}
