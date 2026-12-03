# Agenda Comunidade

Uma aplicação web para cadastro e gerenciamento de eventos comunitários, desenvolvida com HTML, CSS, JavaScript e Java com Spring Boot.

## Sobre o projeto

O Agenda Comunidade é um projeto desenvolvido com o objetivo de praticar o desenvolvimento de aplicações web e a integração entre front-end, back-end e banco de dados.

A aplicação permite cadastrar, visualizar, editar e excluir eventos, armazenando as informações em um banco de dados PostgreSQL.

## Funcionalidades

- Cadastro de eventos.
- Listagem dos eventos cadastrados.
- Edição de eventos existentes.
- Exclusão de eventos.
- Validação dos campos obrigatórios.
- Persistência dos dados no banco de dados.

## Tecnologias utilizadas

**Front-end**
- HTML5
- CSS3
- JavaScript

**Back-end**
- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Bean Validation
- Maven

**Banco de dados**
- PostgreSQL

**Ferramentas**
- IntelliJ IDEA
- Visual Studio Code
- Git e GitHub

## Estrutura do projeto

O projeto está organizado em duas partes principais:

- **Front-end:** responsável pela interface e interação com o usuário.
- **Back-end:** responsável pelas regras da aplicação, processamento das requisições e comunicação com o banco de dados.

O back-end utiliza uma organização em camadas:

- `controller`: recebe e responde às requisições HTTP.
- `service`: concentra a lógica da aplicação.
- `repository`: realiza a comunicação com o banco de dados.
- `model`: representa as entidades da aplicação.
- `config`: contém configurações, como CORS.
- `exception`: centraliza o tratamento de exceções.

## Como executar o projeto

### Pré-requisitos

- Java 21.
- Maven.
- PostgreSQL.
- Visual Studio Code com a extensão Live Server (ou outro servidor local para o front-end).

### 1. Banco de dados

Crie um banco de dados PostgreSQL com o nome:

`agenda_comunidade`

Configure as variáveis de ambiente:

- `DB_URL`: endereço de conexão com o banco.
- `DB_USERNAME`: usuário do PostgreSQL.
- `DB_PASSWORD`: senha do PostgreSQL.

### 2. Back-end

Abra a pasta do back-end na IDE e configure as variáveis de ambiente necessárias.

Execute a classe principal `AgendaComunidadeApplication`.

Por padrão, a API estará disponível em:

`http://localhost:8080`

### 3. Front-end

Abra a pasta do front-end no Visual Studio Code e inicie o Live Server pelo arquivo `index.html`.

A aplicação poderá ser acessada pelo endereço local fornecido pelo Live Server.

## Endpoints da API

| Método HTTP | Endpoint | Descrição |
|---|---|---|
| GET | `/eventos` | Lista todos os eventos |
| GET | `/eventos/{id}` | Busca um evento pelo ID |
| POST | `/eventos` | Cadastra um novo evento |
| PUT | `/eventos/{id}` | Atualiza um evento |
| DELETE | `/eventos/{id}` | Exclui um evento |

## Aprendizados

Este projeto proporcionou a prática de conceitos como:

- Desenvolvimento de uma API REST com Spring Boot.
- Organização de aplicações em camadas.
- Integração entre JavaScript e Java por meio de requisições HTTP.
- Persistência de dados utilizando PostgreSQL e Spring Data JPA.
- Validação de dados e tratamento de exceções.
- Utilização do Git e GitHub para versionamento.

---

Desenvolvido como projeto de aprendizado e prática em desenvolvimento back-end.