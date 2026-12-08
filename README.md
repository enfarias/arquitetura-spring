# Arquitetura Spring (`arquitetura-spring`)

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white)
![H2 Database](https://img.shields.io/badge/H2-In--Memory-09476B?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)

Projeto prático desenvolvido para explorar a arquitetura interna e os fundamentos do **Spring Framework / Spring Boot**, abrangendo desde o ciclo de vida e gerenciamento de beans até a estruturação de uma API REST em camadas com persistência em memória.

---

## Conceitos Abordados

* **Inicialização e Contexto da Aplicação:** uso de `SpringApplicationBuilder`, desativação de banner, configuração de perfis ativos (`producao`, `homologacao`) e inspeção do `ConfigurableApplicationContext` e `ConfigurableEnvironment`.
* **Inversão de Controle (IoC) e Injeção de Dependência (DI):** comparação entre instanciação manual (`ExemploInjecaoDependencia`) e gerenciamento automático pelo contêiner do Spring (`@Component`, `@Service`, `@Configuration`, `@Bean`).
* **Resolução de Ambiguidade de Beans:** uso de `@Primary` e meta-anotações qualificadoras customizadas (`@Aspirado`, `@Eletrico`, `@Turbo` compostas com `@Qualifier`).
* **Escopos e Ciclo de Vida de Beans:** configuração de `@Scope` (`singleton`) e controle de inicialização com `@Lazy`.
* **Configuração Externalizada (`application.yml`):** leitura de propriedades com `@Value` (`ExemploValue`) e mapeamento tipado com `@ConfigurationProperties` + `@EnableConfigurationProperties` (`AppProperties`).
* **Arquitetura MVC e Persistência:** implementação do módulo `todos` com `Entity`, `Repository`, `Service`, `Validator`, `Controller` e tratamento de exceções HTTP (`ResponseStatusException`).

---

## Tecnologias e Dependências

* **Java 21**
* **Spring Boot 4.2.0**
  * `spring-boot-starter-webmvc`
  * `spring-boot-starter-data-jpa`
  * `spring-boot-devtools`
* **H2 Database** (banco de dados relacional em memória)
* **Maven**

---

## Estrutura do Projeto

```text
src/main/java/br/com/treinamento/arquitetura_spring
├── Application.java                     # Inicialização via SpringApplicationBuilder e testes de contexto
├── BeanGerenciado.java                  # Demonstração de @Scope, @Lazy e formas de injeção
├── ExemploInjecaoDependencia.java       # Comparativo de injeção manual sem contêiner Spring
├── ExemploValue.java                    # Leitura de propriedade externa via @Value
├── montadora/
│   ├── Carro.java                       # Modelo base e regra de ignição
│   ├── HondaHRV.java                    # Especialização de Carro
│   ├── Motor.java                       # Especificações do motor
│   ├── Chave.java                       # Chave vinculada à montadora
│   ├── CarroStatus.java                 # Record de resposta da ignição
│   ├── Montadora.java                   # Enum (HONDA, TOYOTA)
│   ├── TipoMotor.java                   # Enum (ASPIRADO, TURBO, ELETRICO)
│   ├── api/
│   │   ├── Aspirado.java                # Qualificador customizado (@Qualifier("motorAspirado"))
│   │   ├── Eletrico.java                # Qualificador customizado (@Qualifier("motorEletrico"))
│   │   ├── Turbo.java                   # Qualificador customizado (@Qualifier("motorTurbo"))
│   │   └── TesteFabricaController.java  # Endpoint POST /carros
│   └── configuration/
│       └── MontadoraConfiguration.java  # Definição dos beans de Motor (@Bean, @Primary, @Scope)
└── todos/
    ├── AppProperties.java               # Mapeamento tipado de app.config (@ConfigurationProperties)
    ├── ConfiguracaoAcessoEmail.java     # Configuração de bean MailSender usando AppProperties
    ├── MailSender.java                  # Componente de envio/simulação de notificações
    ├── TodoEntity.java                  # Entidade JPA mapeada para tb_todo
    ├── TodoRepository.java              # Interface JpaRepository com query method existsByDescricao
    ├── TodoValidator.java               # Regra de validação de unicidade por descrição
    ├── TodoService.java                 # Regras de negócio do módulo todos
    └── TodoController.java              # Endpoints REST (/todos)
```

## Configuração (`application.yml`)

O projeto utiliza configuração externalizada em `src/main/resources/application.yml`:

```yaml
spring:
  application:
    name: arquitetura-spring
  jpa:
    show-sql: true
  main:
    lazy-initialization: false

app:
  montadora:
    motor-padrao: 130
  config:
    variavel: valor da variavel X
    valor1: 500
```

## Como Executar

### Pré-requisitos
* JDK 21+ instalado
* Maven 3.9+ (ou wrapper `./mvnw`)

### Passos

1. Clone o repositório:
   ```bash
   git clone [https://github.com/enfarias/arquitetura-spring.git](https://github.com/enfarias/arquitetura-spring.git)
   cd arquitetura-spring
   ```

2. Execute a aplicação via Maven:
   ```bash
   ./mvnw spring-boot:run
   ```

A aplicação iniciará por padrão em http://localhost:8080.

## Endpoints Disponíveis

### Módulo Montadora (`/carros`)

* **Testar ignição do veículo**
  * `POST /carros`
  * **Body (JSON):**
    ```json
    {
      "montadora": "HONDA",
      "tipo": "Presencial"
    }
    ```
  * **Resposta (`200 OK`):** retorna o status da ignição com os dados do motor injetado (`@Eletrico`)

---

### Módulo TODOs (`/todos`)

* **Cadastrar uma tarefa**
  * `POST /todos`
  * **Body (JSON):**
    ```json
    {
      "descricao": "Estudar arquitetura do Spring Boot",
      "concluido": false
    }
    ```
  * **Respostas:** `200 OK` com a entidade salva ou `409 Conflict` caso já exista um TODO com a mesma descrição

* **Atualizar status de uma tarefa**
  * `PUT /todos/{id}`
  * **Body (JSON):**
    ```json
    {
      "descricao": "Estudar arquitetura do Spring Boot",
      "concluido": true
    }
    ```

* **Buscar tarefa por ID**
  * `GET /todos/{id}`

