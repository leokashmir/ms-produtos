# MS-Produtos

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.2-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.9+-blue.svg)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

Microserviço para gerenciamento de produtos, classificações COSIF e movimentos manuais.

## 📋 Índice

- [Sobre o Projeto](#sobre-o-projeto)
- [Tecnologias](#tecnologias)
- [Arquitetura](#arquitetura)
- [Pré-requisitos](#pré-requisitos)
- [Instalação](#instalação)
- [Configuração](#configuração)
- [Executando o Projeto](#executando-o-projeto)
- [Testes](#testes)
- [API Endpoints](#api-endpoints)
- [Documentação da API](#documentação-da-api)
- [Estrutura do Projeto](#estrutura-do-projeto)
- [Contribuindo](#contribuindo)
- [Licença](#licença)

## 🎯 Sobre o Projeto

O **MS-Produtos** é um microserviço desenvolvido para gerenciar produtos financeiros, suas classificações COSIF (Plano Contábil das Instituições do Sistema Financeiro Nacional) e movimentos manuais associados.

### Funcionalidades Principais

- ✅ **Gestão de Produtos**: CRUD completo de produtos
- ✅ **Classificação COSIF**: Associação de produtos com códigos COSIF
- ✅ **Movimentos Manuais**: Registro e consulta de movimentos manuais
- ✅ **Validações**: Validação de dados com Bean Validation
- ✅ **Documentação**: API documentada com Swagger/OpenAPI
- ✅ **Persistência**: Banco de dados H2 (desenvolvimento) com suporte a PostgreSQL/MySQL

## 🚀 Tecnologias

### Core
- **Java 21** - Linguagem de programação
- **Spring Boot 4.0.2** - Framework principal
- **Maven** - Gerenciamento de dependências

### Frameworks e Bibliotecas
- **Spring Data JPA** - Persistência de dados
- **Spring Web MVC** - API REST
- **Hibernate** - ORM
- **MapStruct** - Mapeamento de objetos
- **Lombok** - Redução de código boilerplate
- **Flyway** - Migração de banco de dados
- **Bean Validation** - Validação de dados

### Banco de Dados
- **H2 Database** - Banco em memória (desenvolvimento)
- Suporte para **PostgreSQL** e **MySQL** (produção)

### Documentação
- **SpringDoc OpenAPI** - Documentação Swagger

### Testes
- **JUnit 5** - Framework de testes
- **Mockito** - Mocks e testes unitários
- **AssertJ** - Assertions fluentes

## 🏗️ Arquitetura

O projeto segue os princípios de **Clean Architecture** e **Domain-Driven Design (DDD)**:

```
┌─────────────────────────────────────────────────────────┐
│                    Presentation Layer                    │
│  (Controllers, DTOs, Mappers, Exception Handlers)       │
└─────────────────────────────────────────────────────────┘
                           ↓
┌─────────────────────────────────────────────────────────┐
│                   Application Layer                      │
│     (Services, Commands, Application DTOs, Mappers)     │
└─────────────────────────────────────────────────────────┘
                           ↓
┌─────────────────────────────────────────────────────────┐
│                     Domain Layer                         │
│        (Entities, Value Objects, Domain Logic)          │
└─────────────────────────────────────────────────────────┘
                           ↓
┌─────────────────────────────────────────────────────────┐
│                 Infrastructure Layer                     │
│    (Repositories, Database Entities, Persistence)       │
└─────────────────────────────────────────────────────────┘
```

### Camadas

- **Presentation**: Controllers REST, DTOs de request/response, validações
- **Application**: Lógica de aplicação, orquestração de casos de uso
- **Domain**: Regras de negócio, entidades de domínio
- **Infrastructure**: Acesso a dados, implementações de repositórios

## 📦 Pré-requisitos

- **Java JDK 21** ou superior
- **Maven 3.9+**
- **IDE** (IntelliJ IDEA, Eclipse, VS Code)
- **Git**

## 🔧 Instalação

1. **Clone o repositório**
```bash
git clone https://github.com/seu-usuario/ms-produtos.git
cd ms-produtos
```

2. **Compile o projeto**
```bash
mvn clean install
```

3. **Execute os testes**
```bash
mvn test
```

## ⚙️ Configuração

### application.properties

O arquivo de configuração principal está em `src/main/resources/application.properties`:

```properties
# Server
server.port=8080

# Database H2 (Development)
spring.datasource.url=jdbc:h2:mem:produtosdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# JPA/Hibernate
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true

# Flyway
spring.flyway.enabled=true
spring.flyway.locations=classpath:db/migration

# Swagger/OpenAPI
springdoc.api-docs.path=/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
```

### Perfis de Ambiente

- **dev** (padrão): H2 em memória
- **prod**: PostgreSQL/MySQL (configurar em `application-prod.properties`)

## 🏃 Executando o Projeto

### Modo Desenvolvimento

```bash
mvn spring-boot:run
```

### Modo Produção

```bash
java -jar target/ms-produtos-0.0.1-SNAPSHOT.jar
```

### Acessar a aplicação

- **API Base URL**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **H2 Console**: http://localhost:8080/h2-console

## 🧪 Testes

### Executar todos os testes

```bash
mvn test
```

### Executar testes específicos

```bash
# Testes de Controllers
mvn test -Dtest="*ControllerTest"

# Testes de Services
mvn test -Dtest="*ServiceTest"

# Testes de Mappers
mvn test -Dtest="*MapperTest"
```

### Cobertura de Testes

```bash
mvn clean test jacoco:report
```

O relatório será gerado em `target/site/jacoco/index.html`

### Estatísticas de Testes

- **Controllers**: 17 testes
- **Services**: 7+ testes
- **Mappers**: 23 testes
- **Total**: 40+ testes unitários

## 📡 API Endpoints

### Produtos

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/produtos` | Lista todos os produtos |
| GET | `/api/produtos/{codigo}` | Busca produto por código |
| POST | `/api/produtos` | Cria novo produto |
| PUT | `/api/produtos/{codigo}` | Atualiza produto |

### Produtos COSIF

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/produtos/{codigoProduto}/cosif` | Lista COSIFs do produto |
| POST | `/api/produtos/{codigoProduto}/cosif` | Adiciona COSIF ao produto |
| PUT | `/api/produtos/{codigoProduto}/cosif/{codigoCosif}` | Atualiza COSIF |
| DELETE | `/api/produtos/{codigoProduto}/cosif/{codigoCosif}` | Remove COSIF |

### Movimentos Manuais

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/produtos/movimento-manual` | Lista movimentos manuais |
| POST | `/api/produtos/movimento-manual` | Cria movimento manual |

## 📚 Documentação da API

### Swagger/OpenAPI

Acesse a documentação interativa em: http://localhost:8080/swagger-ui.html

### Exemplos de Requisições

#### Criar Produto

```bash
POST /api/produtos
Content-Type: application/json

{
  "descricao": "Produto Exemplo",
  "status": "A"
}
```

#### Adicionar COSIF ao Produto

```bash
POST /api/produtos/PROD001/cosif
Content-Type: application/json

{
  "codigoCosif": "COSIF123456",
  "codigoClassificacao": "CLASS001"
}
```

#### Criar Movimento Manual

```bash
POST /api/produtos/movimento-manual
Content-Type: application/json

{
  "mes": 12,
  "ano": 2024,
  "codigoProduto": "PROD001",
  "codigoCosif": "COSIF123456",
  "numeroLancamento": 1001,
  "descricao": "Movimento de teste",
  "valor": 1500.50
}
```

## 📁 Estrutura do Projeto

```
ms-produtos/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── br/com/produtos/
│   │   │       ├── application/          # Camada de Aplicação
│   │   │       │   ├── command/          # Commands
│   │   │       │   ├── dto/              # DTOs de Aplicação
│   │   │       │   ├── mapper/           # Mappers (Domain ↔ DTO)
│   │   │       │   └── services/         # Services
│   │   │       ├── domain/               # Camada de Domínio
│   │   │       │   ├── movimentomanual/  # Agregado MovimentoManual
│   │   │       │   └── produto/          # Agregado Produto
│   │   │       ├── infrastructure/       # Camada de Infraestrutura
│   │   │       │   └── persistence/      # Persistência
│   │   │       │       ├── entity/       # Entidades JPA
│   │   │       │       ├── mapper/       # Mappers (Domain ↔ Entity)
│   │   │       │       └── repository/   # Repositories
│   │   │       └── presentation/         # Camada de Apresentação
│   │   │           └── web/
│   │   │               ├── controller/   # Controllers REST
│   │   │               ├── dto/          # DTOs Request/Response
│   │   │               ├── exception/    # Exception Handlers
│   │   │               └── mapper/       # Mappers (DTO ↔ Domain)
│   │   └── resources/
│   │       ├── application.properties    # Configurações
│   │       └── db/migration/             # Scripts Flyway
│   └── test/
│       └── java/
│           └── br/com/produtos/
│               ├── application/
│               │   ├── mapper/           # Testes de Mappers
│               │   └── services/         # Testes de Services
│               └── presentation/
│                   └── web/
│                       └── controller/   # Testes de Controllers
├── postman/                              # Coleção Postman
├── pom.xml                               # Configuração Maven
└── README.md                             # Este arquivo
```

## 🤝 Contribuindo

Contribuições são bem-vindas! Para contribuir:

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/MinhaFeature`)
3. Commit suas mudanças (`git commit -m 'Adiciona MinhaFeature'`)
4. Push para a branch (`git push origin feature/MinhaFeature`)
5. Abra um Pull Request

### Padrões de Código

- Siga as convenções do Java
- Mantenha a cobertura de testes acima de 80%
- Use nomes descritivos para variáveis e métodos
- Documente código complexo

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

## 👥 Autores

- **Seu Nome** - *Desenvolvimento Inicial*

## 📞 Contato

- Email: seu.email@exemplo.com
- LinkedIn: [Seu LinkedIn](https://linkedin.com/in/seu-perfil)
- GitHub: [@seu-usuario](https://github.com/seu-usuario)

## 🙏 Agradecimentos

- Spring Boot Team
- MapStruct Contributors
- Comunidade Java

---

⭐ Se este projeto foi útil para você, considere dar uma estrela!

**Desenvolvido com ❤️ usando Java e Spring Boot**