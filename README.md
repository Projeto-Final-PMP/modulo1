# Projeto Mod01 - API REST de CRUD de Pessoas

API REST desenvolvida com Spring Boot para gerenciamento de pessoas (CRUD completo) como parte da matéria de Programação Multiplataforma.

## Arquitetura

O projeto utiliza uma arquitetura modular dividida em dois módulos Maven:

- **mod01_domain**: Contém as entidades de domínio, interfaces de repositório, serviços e exceções de negócio.
- **mod01_springboot**: Módulo de infraestrutura com implementação Spring Boot, controllers REST, repositórios MongoDB e configurações.

## Tecnologias Utilizadas

- **Java 21** (Amazon Corretto)
- **Spring Boot 3.5.7**
- **Spring Data MongoDB**
- **Maven** (multi-módulo)
- **Docker & Docker Compose**
- **MongoDB** (banco de dados)
- **Graylog** (centralização de logs)
- **OpenSearch** (backend do Graylog)
- **Logback** (sistema de logs com GELF)

## Endpoints Disponíveis

Base URL: `http://localhost:8080`

### Listar Pessoas
```
GET /v1/pessoa?pagina={numero}
```
**Parâmetros de Query:**
- `pagina` (opcional, padrão: 0): Número da página

**Resposta (200 OK):**
```json
[
  {
    "id": "string",
    "nome": "string",
    "dataDeNascimento": "YYYY-MM-DD"
  }
]
```

### Buscar Pessoa por ID
```
GET /v1/pessoa/{id}
```
**Resposta (200 OK):**
```json
{
  "id": "string",
  "nome": "string",
  "dataDeNascimento": "YYYY-MM-DD"
}
```

### Criar Pessoa
```
POST /v1/pessoa
```
**Request Body:**
```json
{
  "nome": "string",
  "dataDeNascimento": "YYYY-MM-DD"
}
```
**Resposta (201 Created):**
```json
{
  "id": "string",
  "nome": "string",
  "dataDeNascimento": "YYYY-MM-DD"
}
```

### Atualizar Pessoa
```
PUT /v1/pessoa/{id}
```
**Request Body:**
```json
{
  "nome": "string",
  "dataDeNascimento": "YYYY-MM-DD"
}
```
**Resposta (200 OK):**
```json
{
  "id": "string",
  "nome": "string",
  "dataDeNascimento": "YYYY-MM-DD"
}
```

### Deletar Pessoa
```
DELETE /v1/pessoa/{id}
```
**Resposta (200 OK):**
```
Pessoa deletada com sucesso
```

## Como Rodar o Projeto

### Pré-requisitos

- Git
- Java 21
- Docker e Docker Compose

### Passos

1. Clone o repositório:
```bash
git clone https://github.com/Projeto-Final-PMP/modulo1
cd modulo1
```

2. Compile o projeto com Maven:
```bash
./mvnw clean install
```
Este comando irá:
- Limpar builds anteriores
- Compilar os módulos `mod01_domain` e `mod01_springboot`
- Gerar o JAR executável em `mod01_springboot/target/mod01_springboot-0.0.1.jar`

3. Inicie os serviços com Docker Compose:
```bash
docker compose up --build
```
Este comando irá:
- Construir a imagem Docker da aplicação usando o Dockerfile
- Subir o container MongoDB na porta 27017
- Subir o container OpenSearch (backend do Graylog)
- Subir o container Graylog na porta 9000 (interface web) e 12201 (logs UDP)
- Subir o container da aplicação na porta 8080

4. Acesse a aplicação:
- API: http://localhost:8080
- Graylog (logs): http://localhost:9000 (usuário: admin, senha: admin)

## Estrutura de Logs

A aplicação envia logs para o Graylog através do protocolo GELF (Graylog Extended Log Format) via UDP na porta 12201. Os logs podem ser visualizados e filtrados na interface web do Graylog.
