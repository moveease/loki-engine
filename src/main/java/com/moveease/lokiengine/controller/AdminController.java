package com.moveease.lokiengine.controller;

import com.moveease.lokiengine.dto.UpdateInquiryStatusRequest;
import com.moveease.lokiengine.dto.UserResponse;
import com.moveease.lokiengine.exception.ResourceNotFoundException;
import com.moveease.lokiengine.model.Inquiry;
import com.moveease.lokiengine.repository.UserRepository;
import com.moveease.lokiengine.service.InquiryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.moveease.lokiengine.dto.AddUpdateQuote;
import java.util.List;

/**
 * All endpoints here are restricted to ROLE_ADMIN in SecurityConfig
 * (see the "/api/admin/**" rule). Nothing here needs an @PreAuthorize
 * annotation because the security chain already blocks non-admins
 * before the request reaches this controller.
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserRepository userRepository;
    private final InquiryService inquiryService;

    public AdminController(UserRepository userRepository, InquiryService inquiryService) {
        this.userRepository = userRepository;
        this.inquiryService = inquiryService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userRepository.findAll().stream()
                .map(UserResponse::from)
                .toList();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/inquiries")
    public ResponseEntity<List<Inquiry>> getAllInquiries() {
        return ResponseEntity.ok(inquiryService.getAllInquiries());
    }
    @PatchMapping("/inquiries/{id}/status")
    public ResponseEntity<Inquiry> updateStatus(
            @PathVariable Long id,
            @RequestBody UpdateInquiryStatusRequest request) {

        return ResponseEntity.ok(
                inquiryService.updateStatus(id, request.getStatus())
        );
    }
    @PostMapping("/inquiries/{id}/quote")
    public ResponseEntity<?> updateQuote(
            @PathVariable Long id,
            @RequestBody(required = false) AddUpdateQuote quote
    ) {
        if (quote == null || quote.getQuote() == null || quote.getQuote().getQuote() == null) {
            return ResponseEntity.badRequest().body("Quote value is required");
        }

        try {
            Inquiry updated = inquiryService.updateQuote(id, quote.getQuote());
            return ResponseEntity.ok(updated);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
