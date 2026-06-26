# 🎵 Screensound

Projeto feito para exercitar conceitos aprendidos do curso de Java - persistência de dados e consultas com Spring Data JPA - [Alura](https://www.alura.com.br/).

Aplicação console desenvolvida com **Spring Boot** para gerenciamento de artistas e músicas, com persistência em **PostgreSQL** via **Spring Data JPA**, uso de **Lombok** para redução de boilerplate, e integração com IAs generativas (**ChatGPT** e **Google Gemini**) para consulta de informações sobre artistas.

---

## 📋 Sobre o Projeto

O Screensound permite cadastrar artistas e músicas, listá-los, fazer buscas e consultar informações detalhadas sobre um artista diretamente em uma IA. Os dados são armazenados em banco de dados relacional, com o relacionamento entre `Artista` e `Musica` gerenciado pelo JPA.

---

## 🚀 Funcionalidades

| # | Funcionalidade |
|---|---|
| 1 | Cadastrar artista (nome, tipo e gênero), com opção de já vincular uma música |
| 2 | Cadastrar música e vinculá-la a um artista existente |
| 3 | Listar todos os artistas e suas músicas |
| 4 | Buscar músicas por nome de artista |
| 5 | Pesquisar dados sobre um artista via IA (ChatGPT / Gemini) |

---

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Versão |
|---|---|
| Java | 26 |
| Spring Boot | 4.1.0 |
| Spring Data JPA | (via Spring Boot) |
| Spring AI | 2.0.0 |
| Lombok | (via Spring Boot) |
| PostgreSQL Driver | (via Spring Boot) |
| Google GenAI SDK | 1.60.0 |
| OpenAI Java SDK | 4.41.0 |
| Maven | 3.9+ |

**IAs integradas:**
- [OpenAI ChatGPT](https://platform.openai.com/) — modelo `gpt-4o-mini`, ativo no menu
- [Google Gemini](https://aistudio.google.com/) — modelo `gemini-2.0-flash-lite`, via Spring AI (disponível para ativação)

---

## 🗄️ Modelo de Dados

```
┌──────────────────────────────┐         ┌──────────────────────────────┐
│           artistas           │         │           musicas             │
├──────────────────────────────┤         ├──────────────────────────────┤
│ id              BIGSERIAL PK │◄──┐     │ id              BIGSERIAL PK │
│ nome            VARCHAR UQ   │   │     │ titulo          VARCHAR UQ   │
│ tipo            VARCHAR      │   │     │ album           VARCHAR      │
│ genero          VARCHAR      │   └─────│ artista_id      BIGINT FK    │
│ data_nascimento DATE         │         │ duracao_em_seg  INTEGER      │
│ ativo           BOOLEAN      │         │ data_lancamento DATE         │
│ biografia       VARCHAR(1000)│         │ reproducoes     BIGINT       │
└──────────────────────────────┘         └──────────────────────────────┘
```

**Relacionamento:** `Artista` (1) ——< (N) `Musica`
- `@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)` em `Artista`
- `@ManyToOne` com `@JoinColumn(name = "artista_id")` em `Musica`

**Enums disponíveis:**

`TipoArtista`: `SOLO` · `DUPLA` · `BANDA`

`Genero`: Pop · Rock · Sertanejo · Funk · Pagode · Samba · MPB · Forró · Trap · Rap · Hip-Hop · Eletrônica · Gospel · Jazz · Blues · Clássica · Reggae · K-Pop · Indie · Metal · Punk · Country · Lo-fi · R&B · Axé · Tecnobrega · Outro

---

## 📁 Estrutura do Projeto

```
screensound/
├── src/main/java/br/com/alura/screensound/
│   ├── model/
│   │   ├── Artista.java            # Entidade JPA — tabela "artistas" (com Lombok)
│   │   ├── Musica.java             # Entidade JPA — tabela "musicas" (com Lombok)
│   │   ├── Genero.java             # Enum com 27 gêneros musicais
│   │   └── TipoArtista.java        # Enum: SOLO, DUPLA, BANDA
│   ├── repository/
│   │   ├── ArtistaRepository.java  # JpaRepository com Derived Queries
│   │   └── MusicaRepository.java   # JpaRepository com Derived Query e JPQL
│   ├── service/
│   │   ├── ArtistaService.java     # Regras de negócio de artistas
│   │   ├── MusicaService.java      # Regras de negócio de músicas
│   │   ├── ChatGPTService.java     # Integração com OpenAI (gpt-4o-mini) — ATIVO
│   │   └── GeminiService.java      # Integração com Google Gemini via Spring AI — disponível
│   ├── principal/
│   │   └── Principal.java          # Menu interativo e orquestração do fluxo
│   └── ScreensoundApplication.java # Ponto de entrada com CommandLineRunner
└── src/main/resources/
    └── application.yaml            # Configuração do banco e das IAs via variáveis de ambiente
```

---

## ⚙️ Configuração e Execução

### Pré-requisitos

- Java 26+
- Maven 3.9+
- PostgreSQL rodando localmente ou em container
- Chave de API da [OpenAI](https://platform.openai.com/api-keys) e/ou [Google AI Studio](https://aistudio.google.com/)

### 1. Configure o banco de dados

```sql
CREATE DATABASE screensound;
```

### 2. Defina as variáveis de ambiente

```bash
# Banco de dados
export DB_HOST=localhost
export DB_NAME=screensound
export DB_USER=seu_usuario
export DB_PASSWORD=sua_senha

# IAs (configure a que for usar)
export OPENAI_API_KEY=sua_chave_openai
export GEMINI_API_KEY=sua_chave_gemini
```

> No Windows, use `set` no CMD ou configure em Variáveis de Sistema.

### 3. Execute a aplicação

```bash
./mvnw spring-boot:run
```

O JPA criará as tabelas automaticamente (`ddl-auto: update`) na primeira execução.

### 4. Navegue pelo menu

```
*** Screen Sound Músicas ***

1- Cadastrar artistas
2- Cadastrar músicas
3- Listar Artistas e suas músicas
4- Buscar músicas por artistas
5- Pesquisar dados sobre um artista

9 - Sair
```

---

## 🤖 Integração com IA

O projeto implementa **duas integrações** com IAs generativas, sendo a do ChatGPT a ativa por padrão:

### ChatGPT (ativo)
Usa o SDK oficial da OpenAI via `OpenAIOkHttpClient.fromEnv()`, que lê a chave `OPENAI_API_KEY` automaticamente do ambiente.

```java
// ChatGPTService.java
ChatCompletionCreateParams.builder()
    .model("gpt-4o-mini")
    .addUserMessage("Me fale sobre o artista: " + texto)
    .build();
```

### Google Gemini (disponível)
Integrado via **Spring AI 2.0.0** com o starter `spring-ai-starter-model-google-genai`. Implementado em `GeminiService.java`, pode ser ativado substituindo `ChatGPTService` no construtor de `Principal`.

```java
// GeminiService.java — para ativar, descomentar no Principal.java
chatClient.prompt()
    .user("Fale sobre o artista musical: " + nome)
    .call()
    .content();
```

---

## 🔍 Consultas implementadas nos Repositories

**`ArtistaRepository`** — Derived Query Methods:
```java
List<Artista> findByNomeContainingIgnoreCase(String nome);
boolean existsByNomeIgnoreCase(String nome);
```

**`MusicaRepository`** — Derived Query + JPQL:
```java
boolean existsByTitulo(String titulo);
List<Musica> findByArtistaNomeContainingIgnoreCase(String nome); // Derived Query

@Query("SELECT m FROM Artista a JOIN a.musicas m WHERE a.nome ILIKE %:nome%")
List<Musica> buscarMusicaPorArtista(@Param("nome") String nome); // JPQL
```

---

## 💡 Conceitos Praticados

- **Lombok**: `@Data`, `@NoArgsConstructor`, `@ToString.Exclude`, `@Setter(AccessLevel.NONE)` para proteger o `id`
- **Spring Data JPA**: mapeamento com `@Entity`, `@Table`, `@Column`, `@Enumerated(EnumType.STRING)`
- **Relacionamento `@OneToMany` / `@ManyToOne`** com `CascadeType.ALL`
- **Camada de serviço (`@Service`)** com validação de duplicidade antes de persistir
- **Injeção de dependência por construtor** (sem `@Autowired` em atributos)
- **Derived Query Methods** e **JPQL com `@Query` e `@Param`**
- **Enum com `fromString()`** para conversão segura de entrada do usuário
- **Spring AI** com `ChatClient` para integração com Google Gemini
- **OpenAI Java SDK** para integração com ChatGPT via `gpt-4o-mini`
- **Variáveis de ambiente** para configuração segura de credenciais no `application.yaml`
- **`CommandLineRunner`** para aplicações Spring Boot sem servidor web

---

## 📄 Licença

Este projeto está sob a licença MIT. Consulte o arquivo [LICENSE](LICENSE) para mais detalhes.
