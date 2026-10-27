package com.servicehub.config;

import com.servicehub.controller.ServiceController;
import com.servicehub.repository.UserRepository;
import com.servicehub.security.JwtService;
import com.servicehub.service.ServiceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(value = ServiceController.class, properties = "app.security.jwt.secret=MDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODlhYmNkZWY=")
@Import(SecurityConfig.class)
class SecurityRouteTest {
    @Autowired MockMvc mvc;
    @MockitoBean ServiceService service;
    @MockitoBean JwtService jwtService;
    @MockitoBean UserRepository userRepository;

    @Test void rejectsWriteRequestWithoutBearerToken() throws Exception {
        mvc.perform(post("/api/v1/services").contentType("application/json")
                        .content("{\"title\":\"Instalação\",\"description\":\"Ventilador\",\"price\":\"180.00\",\"category\":\"Elétrica\",\"providerId\":1}"))
                .andExpect(status().isUnauthorized());
    }
}
