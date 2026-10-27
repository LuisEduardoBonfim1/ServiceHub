package com.servicehub.controller;
import com.servicehub.security.JwtAuthenticationFilter; import com.servicehub.service.UserService; import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc; import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest; import org.springframework.test.context.bean.override.mockito.MockitoBean; import org.springframework.test.web.servlet.MockMvc; import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post; import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
@WebMvcTest(UserController.class) @AutoConfigureMockMvc(addFilters=false) class UserControllerTest {
 @Autowired MockMvc mvc; @MockitoBean UserService service; @MockitoBean JwtAuthenticationFilter jwtAuthenticationFilter;
 @Test void rejectsInvalidCreateRequest() throws Exception {mvc.perform(post("/api/v1/users").contentType("application/json").content("{\"fullName\":\"\",\"email\":\"invalido\",\"password\":\"123\"}")).andExpect(status().isBadRequest());}
}
