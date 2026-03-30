#  Sistema de Gestão Hospitalar API

API REST desenvolvida com **Java + Spring Boot**, focada em simular um sistema real de gestão hospitalar, com autenticação JWT, controle de acesso por roles e boas práticas de arquitetura backend.

---

##  Tecnologias utilizadas

* Java 17+
* Spring Boot
* Spring Security
* JWT (JSON Web Token)
* Spring Data JPA
* PostgreSQL
* Lombok
* Swagger (OpenAPI)

---

##  Funcionalidades

###  Usuários

* Cadastro de usuários
* Login com autenticação JWT
* Criptografia de senha com BCrypt
* Controle de acesso por roles:

    * `ROLE_ADMIN`
    * `ROLE_MEDICO`

---

###  Pacientes

* Criar paciente
* Listar pacientes
* Buscar por ID
* Deletar paciente

---

###  Médicos

* Cadastro de médicos
* Controle de acesso restrito (ADMIN)

---

###  Consultas

* Agendamento de consultas
* Relacionamento entre paciente e médico
* Listagem de consultas

---

###  Segurança

* Autenticação via JWT
* Filtro de autenticação (`JwtFilter`)
* Autorização com `@PreAuthorize`
* Proteção de rotas

---

###  Tratamento de erros

* Exception Handler global (`@RestControllerAdvice`)
* Respostas padronizadas

---

### Documentação

* Swagger UI integrado
* Testes de endpoints via navegador

---

##  Arquitetura do projeto

```
src/main/java/com/project/agendamento_medico
│
├── controller      → Camada de entrada (API REST)
├── service         → Regras de negócio
├── repository      → Acesso ao banco de dados
├── entity          → Entidades JPA
├── dto             → Objetos de transferência
├── config          → Configurações (Security, JWT, Swagger)
├── exception       → Tratamento de erros
```

---

##  Autenticação

###  Login

**POST** `/auth/login`

```json
{
  "username": "admin",
  "password": "123"
}
```

###  Retorno

```text
TOKEN JWT
```

---

###  Uso do token

Adicionar no header das requisições:

```http
Authorization: Bearer SEU_TOKEN
```

---

##  Cadastro de usuário

**POST** `/auth/register`

```json
{
  "username": "admin",
  "password": "123",
  "role": "ROLE_ADMIN"
}
```

---

## 🛡 Controle de acesso

| Endpoint         | Permissão     |
| ---------------- | ------------- |
| Criar médico     | ADMIN         |
| Listar pacientes | ADMIN         |
| Consultas        | ADMIN, MEDICO |

---

##  Swagger

Acesse:

 http://localhost:8080/swagger-ui/index.html

###  Autenticação no Swagger:

1. Clique em **Authorize**
2. Insira:

```
Bearer SEU_TOKEN
```

---

##  Configuração do projeto

###  application.properties

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/agendamento_medico
spring.datasource.username=postgres
spring.datasource.password=1234

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

##  Exemplos de requisição

### Criar paciente

**POST** `/pacientes`

```json
{
  "nome": "João Silva",
  "cpf": "12345678900",
  "telefone": "11999999999"
}
```

---

##  Como rodar o projeto

```bash
# Clonar repositório
git clone https://github.com/seu-usuario/seu-repo.git

# Entrar na pasta
cd agendamento-medico

# Rodar aplicação
mvn spring-boot:run
```

---

##  Diferenciais do projeto

* Arquitetura em camadas
* Segurança com JWT
* Controle de acesso por roles
* Tratamento global de erros
* Documentação com Swagger
* Boas práticas REST

---

##  Melhorias futuras

* Docker
* Paginação e filtros
* Regras de negócio avançadas
* Testes automatizados (JUnit + Mockito)
* Deploy em nuvem (AWS / Render)

---

##  Autor

Projeto desenvolvido para fins de estudo e portfólio backend Java.

---


