# Oficina Sabino - Backend

Backend do sistema Oficina Sabino, desenvolvido em Kotlin com Spring Boot e PostgreSQL.

## Tecnologias

- Kotlin
- Spring Boot
- Maven
- Spring Web
- Spring Data JPA
- PostgreSQL
- Hibernate
- Bean Validation

## Funcionalidades atuais

- API REST
- Conexão com PostgreSQL
- CRUD de clientes
- CRUD de veículos
- Relacionamento entre cliente e veículo

## Entidades

### Cliente

- id
- nome
- telefone
- cpf

### Veículo

- id
- placa
- modelo
- marca
- ano
- motor
- quilometragem
- cliente

## Endpoints

### Clientes

```http
GET /clientes
POST /clientes
GET /clientes/{id}
PUT /clientes/{id}
DELETE /clientes/{id}
