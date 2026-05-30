# Sistema Automotivo - Gestão de Estoque de Veículos

Projeto desenvolvido em Java com Spring Boot para gerenciamento de estoque de veículos.

## Tecnologias utilizadas

- Java
- Spring Boot
- MySQL
- Spring Data JPA
- Maven
- Postman
- IntelliJ IDEA

## Funcionalidades

- Cadastro de marcas
- Cadastro de modelos
- Cadastro de veículos
- Listagem de registros
- Atualização de veículos
- Exclusão de veículos
- Filtro por status
- Filtro por ano

## Estrutura do projeto


## Configuração no application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/estoque_veiculos
spring.datasource.username=root
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080

## Como executar: 

Abrir o projeto no IntelliJ IDEA.

Verificar se o MySQL está iniciado.

Conferir a senha do banco no application.properties.

## Executar a classe:
EstoqueVeiculosApplication.java

## Endpoints principais:
Marcas:
GET http://localhost:8080/marcas
POST http://localhost:8080/marcas
DELETE http://localhost:8080/marcas/{id}

Modelos:
GET http://localhost:8080/modelos
POST http://localhost:8080/modelos
DELETE http://localhost:8080/modelos/{id}

Veículos:
GET http://localhost:8080/veiculos
POST http://localhost:8080/veiculos
PUT http://localhost:8080/veiculos/{id}
DELETE http://localhost:8080/veiculos/{id}

## Exemplo de cadastro de veículo:
{
  "ano": 2020,
  "cor": "Preto",
  "preco": 95000,
  "quilometragem": 45000,
  "status": "Disponivel",
  "modelo": {
    "id": 1
  }
}
Objetivo do projeto

O objetivo do sistema é auxiliar concessionárias e lojas de veículos no controle de estoque, permitindo cadastrar, consultar, atualizar e remover informações de veículos de forma organizada.
