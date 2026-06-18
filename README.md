# CineLog

Aplicação de linha de comando para gerenciamento de um catálogo pessoal de filmes, desenvolvida em Java puro, sem dependências externas.

---

## Requisitos

- **Java JDK 11+** (recomendado: JDK 17 ou 21)
- Nenhuma biblioteca externa necessária

---

## Como Compilar e Executar

### Linux / macOS

```bash
# 1. Entre na pasta do projeto
cd cinelog

# 2. Compile todos os arquivos Java
javac -d out src/cinelog/*.java

# 3. Execute a aplicação
java -cp out cinelog.Main
```

### Windows (Prompt de Comando)

```cmd
cd cinelog
javac -d out src\cinelog\*.java
java -cp out cinelog.Main
```

> **Dica:** o projeto já inclui a pasta `out/` com os `.class` compilados (gerados pelo IntelliJ). Se preferir, você pode executar diretamente com `java -cp out cinelog.Main` sem recompilar.

---

## Estrutura do Projeto

```
cinelog/
├── src/
│   └── cinelog/
│       ├── Main.java               # Ponto de entrada
│       ├── Movie.java              # Model — entidade Filme
│       ├── MovieRepository.java    # Repository — HashMap + CRUD
│       ├── FavoritesService.java   # Service — gerencia favoritos (Set<Long>)
│       └── MenuHandler.java        # UI — Scanner, menu e interação
└── out/
    └── production/cinelog/cinelog/ # .class compilados
```

---

## Funcionalidades

### CRUD de Filmes

| Opção | Função |
|-------|--------|
| [1] | Cadastrar filme — ID gerado automaticamente |
| [2] | Listar todos os filmes cadastrados |
| [3] | Buscar filme por ID |
| [4] | Editar filme — campos em branco mantêm o valor atual |
| [5] | Remover filme — com confirmação S/N |

### Lista de Favoritos

| Opção | Função |
|-------|--------|
| [6] | Ver filmes favoritos com dados completos |
| [7] | Adicionar favorito(s) — aceita múltiplos IDs separados por vírgula (ex: `1, 3, 7`) |
| [8] | Remover um filme dos favoritos (permanece no catálogo) |

> Ao remover um filme do catálogo (opção 5), ele é automaticamente retirado dos favoritos também.

---

## Atributos do Filme

| Atributo | Tipo | Descrição |
|----------|------|-----------|
| `id` | `Long` | Gerado automaticamente (1, 2, 3...) |
| `titulo` | `String` | Título do filme — obrigatório |
| `diretor` | `String` | Nome do diretor — obrigatório |
| `anoDeLancamento` | `int` | Ano de lançamento (1888–2100) |
| `genero` | `String` | Gênero do filme — obrigatório |
| `nota` | `double` | Nota de 0.0 a 10.0 |

---

## Exemplo de Execução

```
╔══════════════════════════════════════════╗
║                 CineLog                  ║
║       Seu catálogo pessoal de filme      ║
╚══════════════════════════════════════════╝

+------------ MENU PRINCIPAL -------------+
  [1] Cadastrar filme
  [2] Listar todos os filmes
  [3] Buscar filme por ID
  [4] Editar filme
  [5] Remover filme
+--------------- FAVORITOS ---------------+
  [6] Ver favoritos
  [7] Adicionar favorito(s)
  [8] Remover dos favoritos
  [0] Sair
+-----------------------------------------+
  Escolha uma opção: 1

  ▶ CADASTRAR FILME
  ────────────────────────────────────────
  Título: Interestelar
  Diretor: Christopher Nolan
  Ano de lançamento: 2014
  Gênero: Ficção Científica
  Nota (0.0 a 10.0): 9.5

  ✔  Filme cadastrado com sucesso! ID gerado: 1
┌──────────────────────────────────────────┐
│ ID      : 1                              │
│ Título  : Interestelar                   │
│ Diretor : Christopher Nolan              │
│ Ano     : 2014                           │
│ Gênero  : Ficção Científica              │
│ Nota    : 9.5 / 10.0                     │
└──────────────────────────────────────────┘
```

---

## Decisões de Design

- **`MovieRepository`** é o único dono do `HashMap<Long, Movie>` — encapsula todo o acesso a dados.
- **`FavoritesService`** usa `LinkedHashSet<Long>` para garantir unicidade e preservar a ordem de inserção.
- **`MenuHandler`** é a única classe que importa `Scanner` — nenhuma outra camada faz I/O diretamente.
- A edição de campos é totalmente opcional: pressionar Enter em qualquer campo mantém o valor anterior.
- A adição de múltiplos favoritos processa cada ID individualmente — IDs inválidos geram aviso sem interromper os válidos.
