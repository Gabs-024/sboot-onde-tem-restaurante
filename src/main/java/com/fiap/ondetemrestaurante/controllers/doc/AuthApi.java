package com.fiap.ondetemrestaurante.controllers.doc;

import com.fiap.ondetemrestaurante.dto.LoginRequest;
import com.fiap.ondetemrestaurante.dto.LoginResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;

@Tag(name = "Autenticação", description = "Validação de login")
public interface AuthApi {

    @Operation(summary = "Valida login e senha")
    @ApiResponse(responseCode = "200", description = "Credenciais válidas", useReturnTypeSchema = true)
    @InvalidDataResponse
    @ApiResponse(responseCode = "401", description = "Login e/ou senha inválidos",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(ApiExamples.INVALID_CREDENTIALS)))
    LoginResponse login(LoginRequest request);
}