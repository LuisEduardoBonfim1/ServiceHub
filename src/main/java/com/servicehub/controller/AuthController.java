package com.servicehub.controller;

import com.servicehub.model.dto.request.LoginRequest;
import com.servicehub.model.dto.response.TokenResponse;
import com.servicehub.model.dto.response.UserResponse;
import com.servicehub.model.dto.request.RegisterRequest;
import com.servicehub.service.AuthService;
import com.servicehub.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/auth") @Tag(name="Autenticação", description="Login e emissão de JWT")
public class AuthController {
    private final AuthService service; private final UserService users;
    public AuthController(AuthService service, UserService users) { this.service = service; this.users=users; }
    @PostMapping("/register") public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) { return ResponseEntity.status(201).body(users.register(request)); }
    @PostMapping("/login") @Operation(summary="Autenticar usuário", description="Valida e-mail e senha e retorna um JWT de curta duração.")
    @ApiResponses({@ApiResponse(responseCode="200",description="Token emitido"),@ApiResponse(responseCode="400",description="Dados inválidos"),@ApiResponse(responseCode="401",description="Credenciais inválidas")})
    public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginRequest request) { return ResponseEntity.ok(service.login(request)); }
}
