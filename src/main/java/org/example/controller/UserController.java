package org.example.controller;

import org.example.model.entity.User;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

    @RestController
    @RequestMapping("/api/users")
    @CrossOrigin(origins = "*") // Allow React to access this
    public class UserController {

        @Autowired
        private UserService userService;

        // 1. Get Current User Profile
        // Endpoint: GET /api/users/me
        // Header Required: Authorization: Bearer <token>
        @GetMapping("/all/user")
        public User getCurrentUserProfile(Principal principal) {
            // "principal" contains the username from the Token
            String username = principal.getName();

            User user = userService.findByUsername(username);

            // Security Best Practice: Don't send the password hash back to the frontend!
            user.setPassword(null);

            return user;
        }

        // 2. (Optional) Update User Email
        // Endpoint: PUT /api/users/me
        @PutMapping("/update/user")
        public User updateUserProfile(@RequestBody User user, Principal principal) {
            String username = principal.getName();
            User existingUser = userService.findByUsername(username);

            // Only update allowed fields (don't let them update ID or Username here)
            existingUser.setEmail(user.getEmail());

            return userService.updateUser(existingUser);
        }
    }

