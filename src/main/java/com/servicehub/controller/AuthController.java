package com.servicehub.controller;

import com.servicehub.model.dto.request.LoginRequest;
import com.servicehub.model.dto.response.TokenResponse;
import com.servicehub.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/auth") @Tag(name="Autenticação", description="Login e emissão de JWT")
public class AuthController {
    private final AuthService service;
    public AuthController(AuthService service) { this.service = service; }
    @PostMapping("/login") @Operation(summary="Autenticar usuário", description="Valida e-mail e senha e retorna um JWT de curta duração.")
    @ApiResponses({@ApiResponse(responseCode="200",description="Token emitido"),@ApiResponse(responseCode="400",description="Dados inválidos"),@ApiResponse(responseCode="401",description="Credenciais inválidas")})
    public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginRequest request) { return ResponseEntity.ok(service.login(request)); }
}
