package com.moveease.lokiengine.controller;

import com.moveease.lokiengine.model.Role;
import com.moveease.lokiengine.model.User;
import com.moveease.lokiengine.repository.UserRepository;
import com.moveease.lokiengine.service.InquiryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.anyString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserRepository userRepository;

    @MockBean
    private InquiryService inquiryService;

    @Test
    void getUser_shouldReturnUser() throws Exception {

        User user = new User();
        user.setId(1L);
        user.setFullName("John Doe");
        user.setEmail("test@email.com");
        user.setRole(Role.USER);

        when(userRepository.findByEmail(anyString()))
                .thenReturn(Optional.of(user));

        when(inquiryService.getInquiriesByEmail(anyString()))
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/users/test@email.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName").value("John Doe"))
                .andExpect(jsonPath("$.email").value("test@email.com"))
                .andExpect(jsonPath("$.role").value("USER"));
    }
}