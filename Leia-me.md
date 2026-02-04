# Transportadora - API REST (Spring Boot + PostgreSQL)

API REST para gerenciamento de entregas de uma transportadora, com cadastro de caminhões e motoristas.
Inclui regra de negócio para impedir que um caminhão tenha mais de uma entrega ativa ao mesmo tempo.

## Tecnologias
- Java 17
- Spring Boot 4.0.2
- Maven
- Spring Web MVC
- Spring Data JPA (Hibernate)
- PostgreSQL
- Postman (para testes de endpoints)

## Requisitos
- Java 17 instalado
- PostgreSQL instalado e rodando
- (Opcional) Postman

## Configuração do Banco de Dados
Crie um database no PostgreSQL:

- Nome: `transportadora`

Configure o `application.properties` (ou `application.yml`) com seus dados:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/transportadora
spring.datasource.username=postgres
spring.datasource.password=********

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
