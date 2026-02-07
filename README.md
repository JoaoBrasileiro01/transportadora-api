# 🚚 Transportadora - API REST (Spring Boot + PostgreSQL)

API REST para gerenciamento de entregas de uma transportadora, com cadastro de caminhões e motoristas.

O sistema possui regras de negócio que impedem que um caminhão tenha mais de uma entrega ativa ao mesmo tempo (status PENDENTE ou EM_TRANSITO).

Projeto desenvolvido utilizando boas práticas com Spring Boot, JPA e Maven.

---

## 📌 Funcionalidades

- Cadastro de entregas
- Listagem de entregas
- Associação de caminhão e motorista
- Atualização de status da entrega
- Regra de negócio:
    - Um caminhão não pode ter mais de uma entrega ativa
- Persistência em banco PostgreSQL
- Testes via Postman

---

## 🛠 Tecnologias Utilizadas

- Java 17
- Spring Boot 4.0.2
- Maven
- Spring Web MVC
- Spring Data JPA (Hibernate)
- PostgreSQL
- Postman

---

## 📋 Requisitos

Antes de executar o projeto, é necessário ter instalado:

- Java JDK 17+
- Maven
- PostgreSQL
- Git (opcional)
- Postman (opcional para testes)

---

## ⚙️ Configuração do Banco de Dados

### 1️⃣ Criar o banco no PostgreSQL

Abra o pgAdmin ou terminal e execute:

```sql
CREATE DATABASE transportadora;
