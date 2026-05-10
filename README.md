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

Exemplo de cadastro:

{
  "nome": "Bruno Sabino",
  "telefone": "48999999999",
  "cpf": "12345678900"
}
Veículos
GET /veiculos
POST /veiculos
GET /veiculos/{id}
DELETE /veiculos/{id}

Exemplo de cadastro:

{
  "placa": "IVF3878",
  "modelo": "Sandero",
  "marca": "Renault",
  "ano": 2013,
  "motor": "1.0 16v",
  "quilometragem": 120000,
  "cliente": {
    "id": "ID_DO_CLIENTE_AQUI"
  }
}
Banco de dados

Criar banco no PostgreSQL:

CREATE DATABASE oficina_db;

Configuração em:

src/main/resources/application.properties
spring.application.name=oficina

spring.datasource.url=jdbc:postgresql://localhost:5432/oficina_db
spring.datasource.username=postgres
spring.datasource.password=postgres

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
Como rodar

Pelo IntelliJ, execute:

OficinaBackendApplication.kt

Ou pelo terminal:

mvnw.cmd spring-boot:run
Próximos passos
Criar FotoVeiculo
Criar upload de imagens
Criar Orçamento
Criar Peça
Criar Serviço
Criar Histórico
Gerar PDF de fechamento
Integrar com o app mobile
