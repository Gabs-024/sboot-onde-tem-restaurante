package com.fiap.ondetemrestaurante.controllers.doc;

public final class ApiExamples {

    public static final String INVALID_DATA = """
            {
              "title": "Dados inválidos",
              "status": 400,
              "detail": "Um ou mais campos estão inválidos",
              "errors": [
                { "field": "name", "message": "não deve estar em branco" }
              ]
            }
            """;

    public static final String WRONG_PASSWORD = """
            {
              "title": "Senha inválida",
              "status": 400,
              "detail": "Senha atual incorreta"
            }
            """;

    public static final String INVALID_CREDENTIALS = """
            {
              "title": "Não autorizado",
              "status": 401,
              "detail": "Login e/ou senha inválidos"
            }
            """;

    public static final String USER_NOT_FOUND = """
            {
              "title": "Recurso não encontrado",
              "status": 404,
              "detail": "Usuário não encontrado: id 1"
            }
            """;

    public static final String DUPLICATE_EMAIL = """
            {
              "title": "Recurso duplicado",
              "status": 409,
              "detail": "E-mail já cadastrado"
            }
            """;

    private ApiExamples() {
    }
}