# 🌍 API Destinos  
API para gerenciamento de destinos turísticos, construída com **Spring Boot**, **PostgreSQL**, **Spring Data JPA** e **Spring Security**.

A API oferece endpoints para consulta e manipulação de informações, com autenticação e autorização baseadas em usuários armazenados no banco de dados.

---

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3**
- **Spring Web**
- **Spring Data JPA**
- **Spring Security**
- **BCrypt** (criptografia de senhas)
- **PostgreSQL**
- **Maven**

---

## 🏗 Arquitetura do Projeto
```
src/main/java/br/com/agenciaviagem/apidestinos
├── config/ # Configurações gerais (SecurityConfig)
├── controller/ # Controllers REST
├── model/ # Entidades JPA
├── repositories/ # Repositórios JPA
├── security/ # Implementação de autenticação
└── service/ # Regra de negócio (quando necessário)
```

A estrutura segue boas práticas para aplicações Spring Boot modernas.

---

## 🔐 Segurança

A API utiliza **Spring Security com autenticação Basic Auth**, validando:

- Usuários cadastrados no banco
- Senhas criptografadas com BCrypt
- Perfis de acesso (`ROLE_USER`, `ROLE_ADMIN`)

### 🔸 Fluxo de autenticação:
1. O usuário é criado via endpoint público  
2. Senha é criptografada automaticamente  
3. Autenticação é feita via **Basic Auth**  
4. Permissões são liberadas conforme o `role`

---

## 📌 Endpoints Principais

### 🔓 Público  
**POST /users/create**  
Cria um usuário no sistema.

Exemplo:
```json
{
  "username": "admin",
  "password": "123456",
  "role": "ROLE_ADMIN"
}
```
### 🔒 Rotas Protegidas
Endpoint	Permissão Necessária
/user-or-admin	USER ou ADMIN
/admin-only	Apenas ADMIN
Demais endpoints	Autenticação geral

### ⚙️ Configurações de Banco
Arquivo application.properties:

```
spring.datasource.url=jdbc:postgresql://localhost:5433/api_destinos
spring.datasource.username=postgres
spring.datasource.password=SUASENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```
 
 
 ### ▶️ Como Executar
Certifique-se de ter o PostgreSQL rodando

Criar o banco:
```
CREATE DATABASE api_destinos;
```
Clonar o projeto:

```
git clone https://github.com/seu-usuario/api-destinos
```
Rodar:

```
mvn spring-boot:run
```
A aplicação estará disponível em:

```
http://localhost:8080
```

## 👤 Autores
- Enrik Paulo Lemes da Silva
- Marcela Loureiro de Andrade
- Victor Cezar Bonatti Carvalho




---
