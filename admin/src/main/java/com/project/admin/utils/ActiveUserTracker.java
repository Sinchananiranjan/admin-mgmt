package com.project.admin.utils;

import org.springframework.stereotype.Component;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Utility component used to track real‑time active admin users within the system.
 *
 * This class maintains a thread‑safe counter using {@link AtomicInteger} and
 * works alongside {@code ActiveUserController} to provide live updates to the
 * Admin Dashboard "Platform Health" section.
 *
 * Main responsibilities:
 * 	Increment the active user count when an admin logs in or opens a new tab
 *  Decrement the active user count when an admin logs out or closes a tab
 *  Provide the current count to dashboard services for real‑time display
 *
 *
 * <p>The counter resets automatically when the backend restarts.</p>
 */
@Component
public class ActiveUserTracker {

    /** Thread‑safe counter tracking current active admin users */
    private final AtomicInteger activeUsers = new AtomicInteger(0);

    /**
     * Increments the number of active admin users.
     */
    public void increment() {
        activeUsers.incrementAndGet();
    }

    /**
     * Decrements the number of active admin users.
     */
    public void decrement() {
        activeUsers.decrementAndGet();
    }

    /**
     * Retrieves the current number of active admin users.
     *
     * @return the current count of active users
     */
    public int getActiveUsers() {
        return activeUsers.get();
    }
}