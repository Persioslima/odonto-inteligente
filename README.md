
# Odonto Inteligente

API REST para gestão de uma clínica odontológica fictícia, desenvolvida com Java, Spring Boot e MongoDB.

## Sobre o projeto

O Odonto Inteligente é um projeto autoral de desenvolvimento backend, criado com o objetivo de consolidar conhecimentos adquiridos durante a formação em Java e Spring Boot.

O projeto é desenvolvido de forma incremental, com organização em camadas, aplicação de regras de negócio, persistência de dados e integração entre sistemas.

Todos os dados utilizados são fictícios e destinados exclusivamente ao desenvolvimento e aprendizado.

## Contexto e motivação

O projeto surgiu a partir da observação de clínicas odontológicas que ainda utilizam fichas de papel para armazenar informações cadastrais e organizar seus atendimentos.

A proposta é desenvolver uma solução backend que permita centralizar essas informações, facilitar consultas e automatizar processos administrativos.

## Situação atual

O projeto encontra-se em desenvolvimento.

O primeiro módulo implementado é o de gerenciamento de pacientes, com suas funcionalidades validadas manualmente por meio do Bruno e do MongoDB Compass.

## Funcionalidades implementadas

### Módulo de pacientes

- Importação de pacientes por arquivo CSV.
- Cadastro individual de pacientes.
- Listagem de pacientes.
- Consulta de paciente por identificador.
- Atualização de informações cadastrais.
- Inativação de pacientes.
- Reativação de pacientes.
- Geração automática de identificadores.
- Validação de dados de entrada.
- Tratamento global de exceções.
- Prevenção de duplicidade de identificadores em importações sequenciais.

## Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 17 | Linguagem de programação |
| Spring Boot | Desenvolvimento da aplicação backend |
| Spring Web MVC | Construção da API REST |
| Spring Data MongoDB | Persistência e acesso aos dados |
| Jakarta Bean Validation | Validação de dados |
| MongoDB | Banco de dados não relacional |
| OpenCSV | Leitura e processamento de arquivos CSV |
| Docker | Conteinerização do banco de dados |
| Docker Compose | Configuração do ambiente de banco de dados |
| Maven | Gerenciamento de dependências e build |
| Git | Controle de versão |
| Bruno | Testes manuais dos endpoints |
| MongoDB Compass | Consulta e verificação dos dados persistidos |
| IntelliJ IDEA | Ambiente de desenvolvimento |

## Arquitetura do projeto

A aplicação utiliza uma arquitetura em camadas, separando as responsabilidades de cada componente.

| Camada | Responsabilidade |
|---|---|
| Controller | Receber requisições HTTP e retornar respostas |
| Service | Executar as regras de negócio |
| Repository | Realizar operações de persistência |
| Entity | Representar os documentos armazenados no banco |
| Domain | Representar os dados provenientes dos arquivos CSV |
| DTO | Transportar dados de entrada e saída da API |
| Enums | Representar valores predefinidos do sistema |
| Exception | Representar e tratar exceções da aplicação |

### Fluxo de uma requisição

```text
Cliente HTTP (Bruno)
        |
        v
    Controller
        |
        v
      Service
        |
        v
    Repository
        |
        v
      MongoDB
```

## Estrutura do projeto

```text
odonto-inteligente/
|-- collection/
|-- docker/
|   |-- docker-compose.yml
|-- relatorios/
|   |-- pacientes.csv
|-- src/
|   |-- main/
|   |   |-- java/com/odonto/inteligente/
|   |   |   |-- controller/
|   |   |   |-- domain/
|   |   |   |-- dto/
|   |   |   |-- entity/
|   |   |   |-- enums/
|   |   |   |-- exception/
|   |   |   |-- repository/
|   |   |   |-- service/
|   |   |   |-- OdontoInteligenteApplication.java
|   |   |-- resources/
|   |       |-- application.properties
|   |-- test/
|-- .env.example
|-- .gitignore
|-- mvnw
|-- mvnw.cmd
|-- pom.xml
|-- README.md
```

## Regras de negócio implementadas

- Cada paciente possui um identificador único.
- Os identificadores são gerados automaticamente no cadastro individual.
- Pacientes já existentes não são sobrescritos durante importações sequenciais.
- Os campos obrigatórios do cadastro devem ser preenchidos.
- A data de nascimento deve ser anterior à data atual.
- O e-mail deve possuir formato válido.
- Pacientes cadastrados individualmente recebem a situação ATIVO.
- A inativação preserva os dados do paciente.
- Pacientes inativos podem ser reativados.
- Consultas por identificadores inexistentes retornam HTTP 404.
- Requisições com dados inválidos retornam HTTP 400.

## Modelagem de dados

### Coleção pacientes

| Campo | Tipo | Descrição |
|---|---|---|
| idPaciente | String | Identificador único do paciente |
| nomeCompleto | String | Nome completo |
| dataNascimento | LocalDate | Data de nascimento |
| telefone | String | Telefone de contato |
| email | String | Endereço de e-mail |
| cidade | String | Cidade de residência |
| estado | String | Estado de residência |
| situacao | Enum | ATIVO ou INATIVO |
| dataCadastro | LocalDateTime | Data e hora do cadastro |
| idUsuarioCadastro | String | Identificador associado ao cadastro |

O campo idPaciente é representado pelo campo _id no MongoDB.

O identificador do usuário responsável pelo cadastro ainda é simulado, pois o módulo de usuários e a autenticação não foram implementados.

### Coleção sequencias

Responsável pelo armazenamento dos contadores utilizados na geração automática de identificadores.

| Campo | Tipo | Descrição |
|---|---|---|
| id | String | Identificador da sequência |
| valor | Long | Valor atual do contador |

## Endpoints da API

### Pacientes

| Método | Endpoint | Descrição | Sucesso |
|---|---|---|---|
| POST | /pacientes/importar | Importar pacientes do CSV | 200 |
| GET | /pacientes | Listar pacientes | 200 |
| GET | /pacientes/{idPaciente} | Buscar paciente por ID | 200 |
| POST | /pacientes | Cadastrar paciente | 201 |
| PUT | /pacientes/{idPaciente} | Atualizar paciente | 200 |
| PATCH | /pacientes/{idPaciente}/inativar | Inativar paciente | 200 |
| PATCH | /pacientes/{idPaciente}/reativar | Reativar paciente | 200 |

### Códigos de resposta HTTP

| Código | Descrição |
|---|---|
| 200 OK | Operação realizada com sucesso |
| 201 Created | Recurso criado com sucesso |
| 400 Bad Request | Dados de entrada inválidos |
| 404 Not Found | Paciente não encontrado |

## Executando o projeto localmente

### Pré-requisitos

- JDK 17 ou versão compatível.
- Docker com Docker Compose.
- Git.
- Bruno ou outro cliente HTTP.

O projeto disponibiliza o Maven Wrapper, não sendo necessária uma instalação global do Maven.

### 1. Configurar as variáveis de ambiente

Na raiz do projeto, crie uma cópia do arquivo .env.example com o nome .env.

Configure as variáveis:

```properties
MONGO_HOST=localhost
MONGO_PORT=27018
MONGO_DATABASE=odontodb
MONGO_USERNAME=seu_usuario
MONGO_PASSWORD=sua_senha
MONGO_AUTH_DATABASE=admin
```

Substitua os valores de usuário e senha por credenciais destinadas ao ambiente local.

O arquivo .env não deve ser versionado.

### 2. Criar o volume do MongoDB

```bash
docker volume create docker_odonto_dados
```

### 3. Iniciar o banco de dados

Execute na raiz do projeto:

```bash
docker compose --env-file .env -f docker/docker-compose.yml up -d
```

### 4. Verificar o container

```bash
docker ps
```

### 5. Iniciar a aplicação

No Windows:

```bash
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

A aplicação estará disponível em:

```text
http://localhost:8080
```

### 6. Importar os pacientes fictícios

Realize uma requisição POST, sem corpo, para:

```text
http://localhost:8080/pacientes/importar
```

O arquivo relatorios/pacientes.csv contém dez pacientes fictícios.

Em uma base inicialmente vazia, a primeira importação deverá retornar 10.

Uma segunda importação sequencial deverá retornar 0, preservando os registros existentes.

### 7. Encerrar o container

```bash
docker compose --env-file .env -f docker/docker-compose.yml stop
```

## Exemplos de utilização

### Cadastrar paciente

POST /pacientes

```json
{
  "nomeCompleto": "Fernanda Oliveira",
  "dataNascimento": "1992-05-15",
  "telefone": "(00) 00000-0000",
  "email": "fernanda@example.com",
  "cidade": "Praia Grande",
  "estado": "SP"
}
```

Resposta esperada: HTTP 201 Created.

Após a importação inicial dos dez pacientes, em uma base sem cadastros adicionais, o novo paciente receberá o identificador PAC011.

### Consultar paciente

GET /pacientes/PAC011

Resposta esperada: HTTP 200 OK.

### Atualizar paciente

PUT /pacientes/PAC011

```json
{
  "nomeCompleto": "Fernanda Oliveira",
  "dataNascimento": "1992-05-15",
  "telefone": "(00) 00000-0000",
  "email": "fernanda.atualizado@example.com",
  "cidade": "Santos",
  "estado": "SP"
}
```

Resposta esperada: HTTP 200 OK.

### Inativar paciente

PATCH /pacientes/PAC011/inativar

Resposta esperada: HTTP 200 OK.

### Reativar paciente

PATCH /pacientes/PAC011/reativar

Resposta esperada: HTTP 200 OK.

## Validação da aplicação

As funcionalidades foram verificadas manualmente utilizando o Bruno e o MongoDB Compass.

| Cenário verificado | Resultado |
|---|---|
| Importação inicial dos pacientes | Sucesso |
| Reimportação sequencial sem duplicidade | Sucesso |
| Listagem de pacientes | Sucesso |
| Consulta por identificador existente | HTTP 200 |
| Consulta por identificador inexistente | HTTP 404 |
| Cadastro com dados válidos | HTTP 201 |
| Cadastro com dados inválidos | HTTP 400 |
| Atualização cadastral válida | HTTP 200 |
| Atualização cadastral inválida | HTTP 400 |
| Inativação de paciente | HTTP 200 |
| Reativação de paciente | HTTP 200 |
| Verificação da persistência no MongoDB | Sucesso |

A coleção de requisições do Bruno está disponível no diretório collection.

Os exemplos de JSON apresentados nesta documentação podem ser utilizados nas requisições de cadastro e atualização.


## Evidências de funcionamento

### Consulta de pacientes

Requisição GET realizada pelo Bruno, demonstrando a consulta de pacientes e o retorno HTTP 200 OK.

![Consulta de pacientes](docs/imagens/consulta-pacientes.png)

### Validação de dados

Requisição de cadastro com dados inválidos, demonstrando o retorno HTTP 400 Bad Request e as mensagens personalizadas de validação.

![Validação de cadastro](docs/imagens/validacao-cadastro.png)

### Persistência de dados

Visualização dos documentos armazenados na coleção pacientes por meio do MongoDB Compass.

![Persistência no MongoDB](docs/imagens/persistencia-mongodb.png)

### Infraestrutura com Docker

Container do MongoDB em execução, configurado por meio do Docker Compose.

![Container MongoDB](docs/imagens/container-mongodb.png)


## Próximas implementações

- [x] Configuração inicial do projeto.
- [x] Configuração do MongoDB com Docker.
- [x] Módulo de gerenciamento de pacientes.
- [ ] Módulo de usuários.
- [ ] Módulo de serviços odontológicos.
- [ ] Módulo de agendamentos.
- [ ] Módulo de atendimentos.
- [ ] Gerenciamento de retornos.
- [ ] Integração com serviços externos.
- [ ] Processamento assíncrono.
- [ ] Auditoria e rastreabilidade.
- [ ] Testes automatizados.
- [ ] Autenticação e autorização.





## Considerações

Este projeto possui finalidade educacional e profissional, sendo desenvolvido para compor um portfólio de desenvolvimento backend.

A versão atual não possui autenticação, autorização, auditoria completa ou tratamento específico de importações concorrentes.

A aplicação não está preparada para utilização com dados reais de pacientes ou implantação em ambiente de produção.

## Autor

**Pérsio Lima**

Estudante de Desenvolvimento de Software Multiplataforma pela FATEC Praia Grande.

Desenvolvimento Backend | Java | Spring Boot

[GitHub](https://github.com/Persioslima)

[LinkedIn](https://www.linkedin.com/in/persio-lima)
