# Digital Bank API

API REST simplificada para operações bancárias, desenvolvida com Java e Spring Boot.

## Tecnologias Utilizadas

* Java 21
* Spring Boot 3
* Spring Data JPA
* H2 Database
* Maven
* Swagger / OpenAPI
* JUnit 5
* Mockito

---

# Funcionalidades

* Criação de contas
* Consulta de conta por ID
* Transferência entre contas
* Validações de regras de negócio
* Tratamento global de exceções
* Documentação Swagger
* Testes unitários

---

# Como executar o projeto

## Pré-requisitos

* Java 21
* Maven 3.9+

---

## Clonar o projeto

```bash
git clone <URL_DO_REPOSITORIO>
```

---

## Entrar na pasta

```bash
cd digital-bank-api
```

---

## Executar aplicação

```bash
./mvnw spring-boot:run
```

Ou:

```bash
mvn spring-boot:run
```

---

# Swagger

Documentação disponível em:

```text
http://localhost:8080/swagger
```

---

# Console H2

Console do banco disponível em:

```text
http://localhost:8080/h2-console
```

## Configuração do H2

JDBC URL:

```text
jdbc:h2:mem:bankdb
```

User:

```text
sa
```

Password:

```text
(vazio)
```

---

# Exemplos de uso

## Criar conta

### Request

```http
POST /accounts
```

```json
{
  "name": "Teste",
  "initialBalance": 1000
}
```

---

## Buscar conta

### Request

```http
GET /accounts/1
```

---

## Transferência

### Request

```http
POST /transfers
```

```json
{
  "fromAccountId": 1,
  "toAccountId": 2,
  "amount": 100
}
```

---

# Tratamento de erros

A API possui tratamento global de exceções utilizando `@RestControllerAdvice`.

Exemplo de retorno para saldo insuficiente:

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Insufficient balance",
  "timestamp": "2026-05-29T12:00:00"
}
```

---

# Decisões de Design e Arquitetura

## Arquitetura em Camadas

O projeto foi dividido nas seguintes camadas:

* controller
* service
* repository
* entity
* dto
* exception

Essa separação melhora:

* legibilidade
* manutenção
* testabilidade
* responsabilidade de cada camada

---

## Uso de DTOs

Foram utilizados DTOs para entrada de dados da API, evitando expor diretamente as entidades de domínio.

---

## Controle Transacional

As transferências utilizam `@Transactional` para garantir consistência dos dados durante operações financeiras.

---

## Controle de Concorrência

Foi utilizado `PESSIMISTIC_WRITE` para evitar problemas de concorrência em transferências simultâneas.

---

## Tratamento Global de Exceções

Foi implementado um handler global para retornar respostas HTTP padronizadas e apropriadas para erros de negócio e validação.

---

## Banco de Dados H2

Foi utilizado H2 em memória para simplificar a execução do projeto e evitar dependências externas de infraestrutura.

---

# Testes

O projeto possui testes unitários para:

* transferências com sucesso
* saldo insuficiente
* conta inexistente
* transferência para mesma conta
* validações de regras de negócio

---

# Melhorias Futuras

* Persistência em banco relacional real (PostgreSQL)
* Autenticação e autorização
* Histórico completo de transações
* Notificações assíncronas
* Testes de integração
* Dockerização
