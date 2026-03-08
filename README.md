# 📚 Literalura

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-18-blue)
![Maven](https://img.shields.io/badge/Maven-Build-red)
![Status](https://img.shields.io/badge/Status-Concluído-success)

Aplicação de **console desenvolvida em Java com Spring Boot** que consome a API pública **Gutendex**, armazena livros em um banco **PostgreSQL** e permite realizar consultas sobre livros e autores cadastrados.

Este projeto foi desenvolvido como desafio do programa **Oracle Next Education (ONE)** em parceria com a **Alura**, com foco em prática de:

* consumo de APIs
* persistência com banco de dados
* arquitetura em camadas
* manipulação de JSON
* Java + Spring

---

# 📑 Índice

* [🚀 Funcionalidades](#-funcionalidades)
* [🖥️ Demonstração](#️-demonstração)
* [🛠️ Tecnologias](#️-tecnologias)
* [🌐 API Utilizada](#-api-utilizada)
* [🗄️ Banco de Dados](#️-banco-de-dados)
* [📂 Estrutura do Projeto](#-estrutura-do-projeto)
* [⚙️ Configuração](#️-configuração)
* [▶️ Como Executar](#️-como-executar)
* [🧠 Conceitos Aplicados](#-conceitos-aplicados)
* [👩‍💻 Autora](#-autora)

---

# 🚀 Funcionalidades

A aplicação roda totalmente no **terminal** e apresenta um menu interativo.

### 🔎 Buscar livro pelo título

* Consulta a **API Gutendex**
* Registra o livro no banco
* Evita duplicação
* Exibe:

```
Título
Autor(es)
Idioma
Número de downloads
```

---

### 📚 Listar livros registrados

Lista todos os livros armazenados no banco de dados.

---

### 👨‍💻 Listar autores registrados

Exibe todos os autores cadastrados juntamente com seus livros.

---

### 🧑‍🏫 Listar autores vivos em um determinado ano

Permite descobrir quais autores estavam vivos em um ano específico.

---

### 🌎 Listar livros por idioma

Idiomas disponíveis:

| Código | Idioma    |
| ------ | --------- |
| en     | Inglês    |
| es     | Espanhol  |
| fr     | Francês   |
| pt     | Português |

---

# 🖥️ Demonstração

Exemplo de execução no terminal:

```
====== LITERALURA ======

1 - Buscar livro pelo título
2 - Listar livros registrados
3 - Listar autores registrados
4 - Listar autores vivos em um determinado ano
5 - Listar livros em um determinado idioma
0 - Sair

Escolha uma opção: 1
Digite o título do livro: quincas borba
```

Resultado:

```
Título: Quincas Borba
Autor: Machado de Assis
Idioma: pt
Downloads: 1520
```

Caso o livro já exista:

```
⚠️ O livro já existe no banco de dados.
```

---

# 🛠️ Tecnologias

Este projeto foi desenvolvido com:

| Tecnologia      | Uso                           |
| --------------- | ----------------------------- |
| Java 21         | Linguagem principal           |
| Spring Boot     | Estrutura da aplicação        |
| Spring Data JPA | Persistência de dados         |
| Hibernate       | ORM                           |
| PostgreSQL      | Banco de dados                |
| Jackson         | Conversão JSON                |
| Maven           | Gerenciamento de dependências |

---

# 🌐 API Utilizada

O sistema consome a API pública:

🔗 [https://gutendex.com/](https://gutendex.com/)

A **Gutendex** disponibiliza livros do **Projeto Gutenberg**, incluindo:

* título
* autores
* idioma
* downloads

---

# 🗄️ Banco de Dados

O sistema possui duas entidades principais.

## Livro

| Campo           | Descrição               |
| --------------- | ----------------------- |
| id              | Identificador           |
| titulo          | Título do livro         |
| idioma          | Idioma                  |
| numeroDownloads | Quantidade de downloads |

---

## Autor

| Campo          | Descrição          |
| -------------- | ------------------ |
| id             | Identificador      |
| nome           | Nome do autor      |
| anoNascimento  | Ano de nascimento  |
| anoFalecimento | Ano de falecimento |

---

## Relacionamento

```
Livro  ⇄  Autor
ManyToMany
```

* Um livro pode ter vários autores
* Um autor pode ter vários livros

---

# 📂 Estrutura do Projeto

```
src
 ├── console
 │     Biblioteca.java
 │
 ├── domain
 │     ├── model
 │     │      Autor.java
 │     │      Livro.java
 │     │
 │     └── repository
 │            AutorRepository.java
 │            LivroRepository.java
 │
 ├── service
 │      CatalogoService.java
 │      ConectaAPI.java
 │      ConverteDados.java
 │      ResultadoBuscaLivro.java
 │
 ├── dto
 │      AutorAPI.java
 │      LivroAPI.java
 │      GutendexResponse.java
 │
 └── LiteraluraApplication.java
```

---

# ⚙️ Configuração

Arquivo:

```
src/main/resources/application.properties
```

```
spring.datasource.url=jdbc:postgresql://${DB_HOST}:${DB_PORT}/${DB_NAME}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.open-in-view=false
```

---

## Variáveis de ambiente

Configure na sua máquina ou IDE:

```
DB_HOST=localhost
DB_PORT=5432
DB_NAME=literalura
DB_USER=postgres
DB_PASSWORD=sua_senha
```

---

# ▶️ Como Executar

### 1️⃣ Clonar o projeto

```bash
git clone https://github.com/devbeafg/challenge-literalura-alura-one.git
```

---

### 2️⃣ Entrar no diretório

```bash
cd challenge-literalura-alura-one
```

---

### 3️⃣ Criar banco no PostgreSQL

```sql
CREATE DATABASE literalura;
```

---

### 4️⃣ Rodar aplicação

Execute a classe:

```
LiteraluraApplication.java
```

ou via Maven:

```bash
./mvnw spring-boot:run
```

---

# 🧠 Conceitos Aplicados

Durante o desenvolvimento foram aplicados conceitos importantes de backend:

✔ Consumo de API REST
✔ Manipulação de JSON
✔ Persistência com JPA/Hibernate
✔ Relacionamentos ManyToMany
✔ Tratamento de exceções
✔ Arquitetura em camadas
✔ Programação orientada a objetos
✔ Uso de variáveis de ambiente

---

# 👩‍💻 Autora

**Beatriz França Gusmão**

GitHub
[https://github.com/devbeafg](https://github.com/devbeafg)

---

# 🎓 Projeto Educacional

Projeto desenvolvido durante o programa:

**Oracle Next Education (ONE)**
em parceria com a **Alura**.

---
