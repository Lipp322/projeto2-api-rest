# Projeto 2 — API REST e Aplicação Web

## 1. Sobre o projeto

Aplicação desenvolvida em Java com Spring Boot para consulta, gerenciamento e análise de dados sobre ataques cibernéticos.

O sistema utiliza uma API REST integrada ao PostgreSQL e uma interface web desenvolvida com HTML, CSS e JavaScript.

O projeto utiliza os dados armazenados no banco de dados do Projeto 1, sem modificar sua aplicação original.

## 2. Tecnologias utilizadas

- Java 25
- Spring Boot 4.2.0
- Spring Data JPA
- Spring Security
- Spring Validation
- Maven
- PostgreSQL 16
- HTML5
- CSS3
- JavaScript

## 3. Funcionalidades

- Consulta de registros de ataques cibernéticos.
- Cadastro de novos registros.
- Atualização de registros existentes.
- Exclusão lógica de registros.
- Busca de registros por identificador.
- Filtros combinados por tipo de ataque, gravidade e protocolo.
- Paginação dos resultados.
- Estatísticas agrupadas por tipo de ataque.
- Geração assíncrona de relatórios.
- Autenticação HTTP Basic.
- Validação dos dados enviados.
- Tratamento de erros HTTP.
- Internacionalização de mensagens em português e inglês.
- Interface web para consulta e visualização dos dados.

## 4. Configuração do ambiente

### Pré-requisitos

- Java 25.
- PostgreSQL 16.
- Banco de dados `cybersecurity`.
- Visual Studio Code ou outra IDE compatível.

### Configuração do banco de dados

A aplicação utiliza as seguintes configurações:

- Banco: `cybersecurity`
- Usuário: `postgres`
- Endereço: `localhost:5432`

A senha deve ser configurada na variável de ambiente `DB_PASSWORD`.

Não compartilhe essa senha nem a inclua neste arquivo.

## 5. Como executar

Abra o terminal na pasta principal do projeto e execute:

```powershell
.\mvnw.cmd spring-boot:run
```

Após a inicialização, a aplicação estará disponível em:

`http://localhost:8080`

A interface web pode ser acessada em:

`http://localhost:8080/index.html`

## 6. Autenticação

A API utiliza autenticação HTTP Basic por meio do Spring Security.

O usuário padrão exibido durante a inicialização da aplicação é `user`.

A senha temporária é apresentada no terminal durante a inicialização.

As requisições aos endpoints protegidos devem utilizar essas credenciais.

## 7. Endpoints da API

Base URL: `http://localhost:8080`

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/api/ataques` | Lista ataques com paginação |
| GET | `/api/ataques/{id}` | Busca ataque por ID |
| GET | `/api/ataques/filtrar` | Filtra ataques |
| POST | `/api/ataques` | Cadastra ataque |
| PUT | `/api/ataques/{id}` | Atualiza ataque |
| DELETE | `/api/ataques/{id}` | Realiza exclusão lógica |
| GET | `/api/ataques/estatisticas/tipos` | Consulta estatísticas |
| GET | `/api/ataques/relatorio/assinc` | Gera relatório assíncrono |
| GET | `/api/mensagens/sucesso` | Consulta mensagem internacionalizada |

### Exemplos de consulta

Listagem paginada:

`GET /api/ataques?pagina=0&tamanho=10`

Filtro combinado:

`GET /api/ataques/filtrar?tipoAtaque=Malware&gravidade=High&protocolo=TCP&pagina=0&tamanho=10`

Estatísticas:

`GET /api/ataques/estatisticas/tipos`

Mensagem em português:

`GET /api/mensagens/sucesso`

Para testar a mensagem em inglês, utilize o cabeçalho:

`Accept-Language: en-US`

Para português:

`Accept-Language: pt-BR`

## 8. Exclusão lógica

Os registros não são removidos fisicamente do banco de dados.

A exclusão é realizada por meio do campo `excluido`, que recebe o valor `true`.

As consultas normais ignoram os registros excluídos logicamente.

## 9. Interface web

A aplicação possui uma interface desenvolvida com HTML, CSS e JavaScript, que consome os endpoints da API.

A página permite:

- Visualizar estatísticas dos ataques.
- Consultar registros.
- Aplicar filtros combinados.
- Visualizar os resultados em uma tabela.

## 10. Banco de dados

O banco utilizado é PostgreSQL, com a tabela `ataques_ciberneticos`.

Os registros originais do Projeto 1 são preservados. A aplicação do Projeto 2 utiliza o campo adicional `excluido` para implementar a exclusão lógica.

---

**Projeto acadêmico — Análise e Desenvolvimento de Sistemas.**