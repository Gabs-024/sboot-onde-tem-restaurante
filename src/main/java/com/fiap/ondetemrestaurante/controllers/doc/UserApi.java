package com.fiap.ondetemrestaurante.controllers.doc;

import com.fiap.ondetemrestaurante.dto.ChangePasswordRequest;
import com.fiap.ondetemrestaurante.dto.CreateUserRequest;
import com.fiap.ondetemrestaurante.dto.UpdateUserRequest;
import com.fiap.ondetemrestaurante.dto.UserResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "Usuários", description = "Cadastro, consulta, atualização e exclusão")
public interface UserApi {

    @Operation(summary = "Cadastra um usuário")
    @ApiResponse(responseCode = "201", description = "Usuário cadastrado", useReturnTypeSchema = true)
    @InvalidDataResponse
    @DuplicateResponse
    ResponseEntity<UserResponse> create(CreateUserRequest request);

    @Operation(summary = "Busca um usuário por id")
    @ApiResponse(responseCode = "200", description = "Usuário encontrado", useReturnTypeSchema = true)
    @UserNotFoundResponse
    UserResponse findById(Long id);

    @Operation(summary = "Busca usuários por nome",
            description = "Aceita parte do nome. Sem o parâmetro, devolve todos.")
    @ApiResponse(responseCode = "200", description = "Lista de usuários, que pode ser vazia",
            useReturnTypeSchema = true)
    List<UserResponse> findByName(String name);

    @Operation(summary = "Atualiza os dados de um usuário", description = "Não altera a senha.")
    @ApiResponse(responseCode = "200", description = "Usuário atualizado", useReturnTypeSchema = true)
    @InvalidDataResponse
    @UserNotFoundResponse
    @DuplicateResponse
    UserResponse update(Long id, UpdateUserRequest request);

    @Operation(summary = "Troca a senha de um usuário")
    @ApiResponse(responseCode = "204", description = "Senha alterada")
    @ApiResponse(responseCode = "400", description = "Senha atual incorreta ou dados inválidos",
            content = @Content(
                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class),
                    examples = {
                            @ExampleObject(name = "Senha atual incorreta", value = ApiExamples.WRONG_PASSWORD),
                            @ExampleObject(name = "Dados inválidos", value = ApiExamples.INVALID_DATA)
                    }))
    @UserNotFoundResponse
    void changePassword(Long id, ChangePasswordRequest request);

    @Operation(summary = "Exclui um usuário")
    @ApiResponse(responseCode = "204", description = "Usuário excluído")
    @UserNotFoundResponse
    void delete(Long id);
}