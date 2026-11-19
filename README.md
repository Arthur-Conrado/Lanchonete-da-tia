# Lanchonete da Tia

API REST para gerenciamento de uma lanchonete, desenvolvida com Java e Spring Boot. O projeto centraliza o cadastro de clientes, funcionários e produtos, além da criação e consulta de pedidos com cálculo automático do valor total.

**Status:** Em desenvolvimento  
**Versão:** 1.0.0

## Sobre o projeto

O **Lanchonete da Tia** foi criado para praticar a construção de APIs REST seguindo uma arquitetura em camadas com Spring Boot. A aplicação representa o fluxo básico de uma lanchonete: cadastro dos dados operacionais e registro de pedidos associados a clientes, funcionários e produtos.

O banco de dados utilizado é o H2 em memória. Portanto, os dados são criados durante a execução e removidos ao reiniciar a aplicação.

## Funcionalidades

- Cadastro, consulta, atualização e exclusão de clientes
- Cadastro de endereço relacionado ao cliente
- Cadastro, consulta, atualização e exclusão de funcionários
- Cadastro, consulta, atualização e exclusão de produtos
- Produtos organizados nas categorias `BEBIDA`, `SALGADO` e `DOCE`
- Criação de pedidos com múltiplos itens
- Associação de cada pedido a um cliente e um funcionário
- Cálculo automático do valor unitário, subtotal e valor total
- Consulta e exclusão de pedidos
- Suporte a requisições de origens diferentes por configuração CORS

## Tecnologias

- Java 21
- Spring Boot 3.2
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- Bean Validation
- Lombok
- Maven
- Postman

## Arquitetura

```text
src/main/java/com/lanchonete/api
├── controller   # Endpoints REST e respostas HTTP
├── dto          # Objetos usados na entrada e saída da API
├── entity       # Entidades persistidas pelo JPA
├── repository   # Acesso aos dados
├── service      # Regras de negócio
└── LanchoneteApiApplication.java
```

O projeto separa responsabilidades entre controladores, serviços, repositórios, entidades e DTOs. A API utiliza JPA/Hibernate para persistência e Lombok para reduzir a escrita de métodos repetitivos.

## Como executar

### Pré-requisitos

- JDK 21 instalado
- Maven 3.8 ou superior
- Porta `8080` disponível

### Passo a passo

Clone o repositório:

```bash
git clone https://github.com/Arthur-Conrado/Lanchonete-da-tia.git
cd Lanchonete-da-tia/lanchonete-api
```

Inicie a API:

```bash
mvn spring-boot:run
```

Alternativamente, gere e execute o arquivo JAR:

```bash
mvn clean package
java -jar target/lanchonete-api-1.0.0.jar
```

A aplicação ficará disponível em:

```text
http://localhost:8080
```

## Console do banco H2

Para consultar os dados em desenvolvimento, acesse:

```text
http://localhost:8080/h2-console
```

Credenciais configuradas:

```text
JDBC URL: jdbc:h2:mem:testdb
Usuário: sa
Senha:
```

> Os dados são armazenados somente em memória e são apagados quando a aplicação é encerrada.

## Endpoints da API

### Clientes

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/api/clientes` | Cadastra um cliente |
| `GET` | `/api/clientes` | Lista todos os clientes |
| `GET` | `/api/clientes/{id}` | Busca um cliente por ID |
| `PUT` | `/api/clientes/{id}` | Atualiza um cliente |
| `DELETE` | `/api/clientes/{id}` | Remove um cliente |

### Produtos

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/api/produtos` | Cadastra um produto |
| `GET` | `/api/produtos` | Lista todos os produtos |
| `GET` | `/api/produtos/{id}` | Busca um produto por ID |
| `PUT` | `/api/produtos/{id}` | Atualiza um produto |
| `DELETE` | `/api/produtos/{id}` | Remove um produto |

### Funcionários

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/api/funcionarios` | Cadastra um funcionário |
| `GET` | `/api/funcionarios` | Lista todos os funcionários |
| `GET` | `/api/funcionarios/{id}` | Busca um funcionário por ID |
| `PUT` | `/api/funcionarios/{id}` | Atualiza um funcionário |
| `DELETE` | `/api/funcionarios/{id}` | Remove um funcionário |

### Pedidos

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/api/pedidos` | Cria um pedido |
| `GET` | `/api/pedidos` | Lista todos os pedidos |
| `GET` | `/api/pedidos/{id}` | Busca um pedido por ID |
| `DELETE` | `/api/pedidos/{id}` | Remove um pedido |

## Exemplos de requisição

### Criar um cliente

```bash
curl --request POST http://localhost:8080/api/clientes \
  --header "Content-Type: application/json" \
  --data '{
    "nome": "João Silva",
    "telefone": "(11) 98765-4321",
    "endereco": {
      "rua": "Rua das Flores",
      "numero": "123",
      "complemento": "Apto 45",
      "bairro": "Centro",
      "cidade": "São Paulo",
      "estado": "SP",
      "cep": "01310-100"
    }
  }'
```

### Criar um produto

```bash
curl --request POST http://localhost:8080/api/produtos \
  --header "Content-Type: application/json" \
  --data '{
    "nome": "Pastel de Carne",
    "preco": 8.50,
    "categoria": "SALGADO"
  }'
```

### Criar um funcionário

```bash
curl --request POST http://localhost:8080/api/funcionarios \
  --header "Content-Type: application/json" \
  --data '{
    "nome": "Marlene",
    "cargo": "Proprietária",
    "salario": 3000.00
  }'
```

### Criar um pedido

Após cadastrar pelo menos um cliente, um funcionário e um produto:

```bash
curl --request POST http://localhost:8080/api/pedidos \
  --header "Content-Type: application/json" \
  --data '{
    "clienteId": 1,
    "funcionarioId": 1,
    "itens": [
      {
        "produtoId": 1,
        "quantidade": 2
      }
    ]
  }'
```

Uma coleção completa para testes está disponível em [`Lanchonete-Collection.postman_collection.json`](lanchonete-api/Lanchonete-Collection.postman_collection.json).

## Modelo de dados

O domínio da aplicação é composto pelas seguintes entidades:

- **Cliente:** dados pessoais e endereço
- **Endereço:** rua, número, complemento, bairro, cidade, estado e CEP
- **Funcionário:** nome, cargo e salário
- **Produto:** nome, preço e categoria
- **Pedido:** data, valor total, cliente e funcionário
- **ItemPedido:** produto, quantidade, preço unitário e subtotal

Os pedidos armazenam uma lista de itens. O subtotal de cada item é calculado com base na quantidade e no preço unitário do produto no momento da criação do pedido.

## Próximos passos

- Persistência em banco de dados relacional como PostgreSQL
- Migrações de banco com Flyway
- Autenticação e autorização com Spring Security
- Validação avançada dos dados de entrada
- Tratamento padronizado de erros
- Testes unitários e de integração
- Documentação interativa com Swagger/OpenAPI
- Paginação e filtros nas listagens
- Docker e Docker Compose
- Front-end para consumo da API

## Autor

Desenvolvido por [Arthur Conrado](https://github.com/Arthur-Conrado).
