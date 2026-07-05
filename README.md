# BoxMusic

Aplicação de linha de comando desenvolvida em **Java com Spring Boot** para cadastro e consulta de **Artistas**, **Músicas** e **Álbuns**, com integração à API do **Google Gemini** para geração de informações complementares sobre artistas.



---

## 📋 Sobre o projeto

O sistema permite gerenciar um catálogo musical via terminal, oferecendo operações de CRUD básico para artistas, músicas e álbuns, além de consultas relacionais (músicas de um artista, álbuns de um artista) e enriquecimento de dados via IA generativa.

### Funcionalidades

- ✅ Cadastrar artistas (nome, nacionalidade, ano de nascimento, gênero musical)
- ✅ Listar todos os artistas cadastrados
- ✅ Cadastrar músicas vinculadas a um artista
- ✅ Listar músicas de um artista específico
- ✅ Cadastrar álbuns, com opção de vincular músicas existentes
- ✅ Listar álbuns de um artista
- ✅ Buscar informações detalhadas sobre um artista via **Google Gemini API**

---

## 🛠️ Tecnologias utilizadas

- **Java 17+**
- **Spring Boot** (Spring Data JPA)
- **Banco de dados relacional** (PostgreSQL/MySQL — ajustar conforme configuração)
- **Google Gemini API** (consulta de informações sobre artistas)
- **Maven** (gerenciamento de dependências)

---

## 📁 Estrutura do projeto

```
boxmusic
└── src/main/java/com/zedev/boxmusic
    ├── BoxmusicApplication.java
    ├── config/
    │   └── AppConfig.java
    ├── model/
    │   ├── Album.java
    │   ├── Artista.java
    │   ├── Genero.java
    │   └── Musica.java
    ├── principal/
    │   └── Principal.java
    ├── repository/
    │   ├── AlbumRepository.java
    │   ├── ArtistaRepository.java
    │   └── MusicaRepository.java
    ├── service/
    │   ├── AlbumService.java
    │   ├── ArtistaService.java
    │   ├── ConsultaGeminiGoogle.java
    │   ├── InformacaoArtistaService.java
    │   └── MusicaService.java
    └── util/
        └── ConsoleUtils.java           
```

---

## ▶️ Como executar

### Pré-requisitos

- JDK 17 ou superior instalado
- Maven instalado (ou usar o wrapper `./mvnw`)
- Banco de dados configurado e em execução
- Chave de API do Google Gemini ([obtenha aqui](https://ai.google.dev/))

### Passo a passo

1. Clone o repositório:
   ```bash
   git clone git@github.com:JoseFreires/BoxMusic.git
   cd boxmusic
   ```

2. Configure as variáveis de ambiente ou o arquivo `application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/seu_banco
   spring.datasource.username=seu_usuario
   spring.datasource.password=sua_senha

   gemini.api.key=SUA_CHAVE_AQUI
   ```

3. Execute a aplicação:
   ```bash
   ./mvnw spring-boot:run
   ```

4. Interaja com o menu exibido no terminal:
   ```
   1 - Cadastrar Artistas
   2 - Listar Artistas
   3 - Cadastrar Músicas
   4 - Listar Músicas do Artista
   5 - Cadastrar Album
   6 - Listar Albums do Artista
   7 - Buscar dados sobre Artista

   0 - Sair
   ```

---

## 🗺️ Roadmap / Melhorias futuras

- [ ] Testes unitários e de integração
- [ ] Exportação de relatórios (CSV/PDF)
- [ ] Interface web ou API REST como alternativa ao console

---


## 👤 Autor

Desenvolvido por **[José Freires]** — [LinkedIn](https://linkedin.com) | [GitHub](https://github.com/JoseFreires)