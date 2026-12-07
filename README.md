# 🚀 USERCORE

### Identidade. Segurança. Controlar.

**UserCore** é uma API REST desenvolvida em Java com Spring Boot, projetada para centralizar o gerenciamento de usuários, autenticação e controle de acesso de maneira segura, organizada e escalável.

O projeto tem como objetivo aplicar boas práticas de desenvolvimento Backend, arquitetura em camadas, princípios SOLID e padrões utilizados em aplicações modernas.

---

## 🎯 Objetivo

Construir uma solução Backend robusta para gerenciamento de identidades, permitindo que aplicações tenham uma estrutura centralizada para administrar usuários e suas permissões.

## ⚙️ Funcionalidades

- [ ] Cadastro de usuários
- [ ] Consulta de usuários por ID
- [ ] Listagem de usuários
- [ ] Atualização de usuários
- [ ] Exclusão de usuários
- [ ] Autenticação com JWT
- [ ] Criptografia de senhas
- [ ] Controle de permissões e roles
- [ ] Validação de dados
- [ ] Tratamento global de exceções
- [ ] Documentação com Swagger

## 🛠️ Tecnologias

- **Java 21** — Linguagem principal
- **Spring Boot** — Framework Backend
- **Spring Security** — Segurança e autenticação
- **Spring Data JPA** — Persistência de dados
- **PostgreSQL** — Banco de dados relacional
- **JWT** — Autenticação baseada em tokens
- **Maven** — Gerenciamento de dependências
- **Docker** — Containerização
- **Swagger/OpenAPI** — Documentação da API

## 🏗️ Arquitetura

O projeto utiliza arquitetura em camadas para manter responsabilidades bem definidas e facilitar manutenção e evolução.

```text
src/main/java
└── com/usercore
    ├── config
    ├── controller
    ├── dto
    ├── entity
    ├── exception
    ├── repository
    ├── security
    └── service
```

## 🚀 Como executar

### Pré-requisitos

- Java 21+
- Maven
- PostgreSQL

### Clone o repositório

```bash
git clone https://github.com/weverton-msilva/UserCore.git
cd UserCore
```

### Execute a aplicação

```bash
./mvnw spring-boot:run
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

## 📡 Endpoints planejados

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/users` | Criar usuário |
| GET | `/api/users` | Listar usuários |
| GET | `/api/users/{id}` | Buscar usuário |
| PUT | `/api/users/{id}` | Atualizar usuário |
| DELETE | `/api/users/{id}` | Excluir usuário |
| POST | `/api/auth/login` | Autenticar |

## 🔐 Segurança

A segurança é um dos pilares do USERCORE.

O projeto prevê:
- Senhas armazenadas com hash seguro.
- Autenticação baseada em JWT.
- Controle de acesso por permissões.
- Validação de entradas.
- Proteção de endpoints.

## 📚 Aprendizados

O USERCORE também é um projeto de evolução técnica, com foco em:

- Desenvolvimento de APIs REST.
- Programação Orientada a Objetos.
- Princípios SOLID.
- Spring Framework.
- Persistência de dados.
- Segurança Backend.
- Boas práticas de arquitetura.

## 👨‍💻 Autor

Desenvolvido por **Weverton Martins Silva**.

---

<p align="center">
  <strong>USERCORE</strong><br>
  Identidade. Segurança. Controlar.
</p>