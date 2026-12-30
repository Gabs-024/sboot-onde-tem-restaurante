# Onde Tem Restaurante API

Backend para gestão de usuários de uma rede de restaurantes, com cadastro de
donos de restaurante e clientes, busca por nome, troca de senha e validação de
login. Tech Challenge da Fase 1 da pós-graduação FIAP.

## Tecnologias

- Java 21 e Spring Boot 4.2
- Spring Data JPA e Bean Validation
- PostgreSQL 17 e Flyway
- BCrypt (spring-security-crypto)
- springdoc-openapi (Swagger)
- JUnit e Mockito
- Docker e Docker Compose

## Pré-requisitos

- Git
- Docker com Docker Compose

## Como executar

```bash
git clone https://github.com/Gabs-024/sboot-onde-tem-restaurante.git
cd sboot-onde-tem-restaurante
cp .env.example .env
docker compose up --build -d
```

A API fica em `http://localhost:8081`. Se a porta estiver ocupada, altere
`SERVER_PORT` no arquivo `.env`.

Para encerrar: `docker compose down`

### Variáveis de ambiente

| Variável      | Descrição                    | Exemplo              |
|---------------|------------------------------|----------------------|
| `DB_NAME`     | Nome do banco                | `restaurant`         |
| `DB_PORT`     | Porta do banco no computador | `5432`               |
| `DB_USER`     | Usuário do banco             | `example`            |
| `DB_PASSWORD` | Senha do banco               | `example`            |
| `SERVER_PORT` | Porta da API no computador   | `8081`               |

## Documentação

- Swagger: http://localhost:8081/swagger-ui.html
- Especificação OpenAPI: `docs/openapi.yaml`
- Relatório técnico: `docs/relatorio-tecnico.pdf`

## Endpoints

| Método  | Rota                          | Descrição                         |
|---------|-------------------------------|-----------------------------------|
| POST    | `/api/v1/users`               | Cadastra um usuário               |
| GET     | `/api/v1/users?name=`         | Busca por nome                    |
| GET     | `/api/v1/users/{id}`          | Busca por id                      |
| PUT     | `/api/v1/users/{id}`          | Atualiza os dados, exceto a senha |
| PATCH   | `/api/v1/users/{id}/password` | Troca a senha                     |
| DELETE  | `/api/v1/users/{id}`          | Exclui                            |
| POST    | `/api/v1/auth/login`          | Valida login e senha              |

## Testes

- **Postman:** importe os arquivos da pasta `postman/`, selecione o environment
  e execute a coleção.
- **Unitários:** `./mvnw test -Dtest=UserServiceTest,AuthServiceTest` (requer JDK 21)

## Integrante

- Gabriel Ferreira de Souza - RM379567