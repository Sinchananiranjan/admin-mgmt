package com.project.admin.controller;

import com.project.admin.utils.ActiveUserTracker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller responsible for tracking real‑time active admin users
 * within the Admin Dashboard.
 *
 * This controller exposes endpoints that increment or decrement the
 * active user count based on login, logout, or browser tab events.
 * The values collected here are displayed in the "Platform Health"
 * section of the Admin Dashboard.
 *
 * Main responsibilities of this controller:
 * 
 *     Increase active admin count when an admin logs in or opens the dashboard
 *     Decrease active admin count when an admin logs out or closes the tab
 *     Act as a lightweight real‑time tracking mechanism for UI refresh polling
 *  
 *
 * The tracking logic is delegated to {@link ActiveUserTracker}, which 
 * maintains a thread‑safe counter using an {@code AtomicInteger}.
 */
@RestController
@RequestMapping("/admin/active")
@CrossOrigin(origins = "*")
public class ActiveUserController {

    @Autowired
    private ActiveUserTracker activeUserTracker;

    /**
     * Increments the count of active admin users.
     *
     * This endpoint is typically called when:
     * 
     *     An admin successfully logs in
     *     The admin opens a new dashboard tab
     *
     */
    @PostMapping("/increment")
    public void increment() {
        activeUserTracker.increment();
    }

    /**
     * Decrements the count of active admin users.
     *
     * This endpoint is typically called when:
     * 
     *     An admin logs out 
     *     The browser tab or window is closed
     *
     */
    @PostMapping("/decrement")
    public void decrement() {
        activeUserTracker.decrement();
    }
}