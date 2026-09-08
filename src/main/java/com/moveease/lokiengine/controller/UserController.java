package com.moveease.lokiengine.controller;

import com.moveease.lokiengine.dto.UserResponse;
import com.moveease.lokiengine.model.Inquiry;
import com.moveease.lokiengine.model.User;
import com.moveease.lokiengine.repository.UserRepository;
import com.moveease.lokiengine.service.InquiryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;
    private final InquiryService inquiryService;

    public UserController(UserRepository userRepository, InquiryService inquiryService) {
        this.userRepository = userRepository;
        this.inquiryService = inquiryService;
    }

    /**
     * Returns a user's profile plus the moving requests they've submitted.
     * Restricted to the account owner or an admin — without this check,
     * any logged-in user could view anyone else's inquiries just by
     * knowing their email.
     */
    @GetMapping("/{email}")
    public ResponseEntity<UserResponse> getUser(@PathVariable String email,
                                                 @AuthenticationPrincipal UserDetails principal) {

        if (principal == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Please log in to view this page.");
        }

        boolean isSelf = principal.getUsername().equalsIgnoreCase(email);
        boolean isAdmin = principal.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!isSelf && !isAdmin) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only view your own account.");
        }

        User user = userRepository.findByEmail(email)
                .orElse(null);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        List<Inquiry> inquiries = inquiryService.getInquiriesByEmail(email);

        UserResponse response = UserResponse.from(user);
        response.setInquiries(inquiries);

        return ResponseEntity.ok(response);
    }
}
