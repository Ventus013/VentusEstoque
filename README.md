# Ventus Estoque

API REST para gerenciamento de estoque, desenvolvida com Java e Spring Boot.

O projeto surgiu como uma forma de aprofundar meus conhecimentos em desenvolvimento backend Java, aplicando na prática conceitos de orientação a objetos, regras de negócio, persistência de dados e segurança.

## Funcionalidades

- Cadastro, consulta, atualização e desativação de produtos.
- Registro de entradas e saídas de estoque.
- Validação de quantidades e controle de saldo de estoque.
- Histórico de movimentações com paginação.
- Cadastro de usuários e autenticação com JWT.
- Controle de acesso baseado em perfis de usuário.
- Tratamento centralizado de exceções.

## Tecnologias utilizadas

- Java
- Spring Boot
- Spring Data JPA / Hibernate
- Spring Security e JWT
- PostgreSQL
- Flyway
- Maven
- Git e GitHub

## Organização do código

O projeto separa as responsabilidades entre controllers, services, repositories, entidades, DTOs e mappers.

As regras relacionadas ao saldo de estoque ficam na entidade de produto, evitando alterações inválidas na quantidade disponível. O registro de movimentações utiliza transações para manter a consistência entre o saldo do produto e seu histórico.

O Flyway é utilizado para versionar a estrutura do banco de dados.

## Como executar localmente

### Pré-requisitos

- JDK compatível com a versão definida no `pom.xml`.
- PostgreSQL em execução e um banco de dados criado.
- Git.

### Configuração

1. Clone o repositório: `git clone https://github.com/Ventus013/VentusEstoque.git`.
2. Acesse a pasta do projeto: `cd VentusEstoque`.
3. Copie o arquivo `.env.example` para um novo arquivo chamado `.env`, na raiz do projeto.
4. Preencha as variáveis com suas próprias configurações:

| Variável | Descrição |
| --- | --- |
| `DB_URL` | URL JDBC do PostgreSQL |
| `DB_USER` | Usuário do banco de dados |
| `DB_PASSWORD` | Senha do banco de dados |
| `JWT_SECRET` | Chave secreta aleatória de pelo menos 32 bytes, codificada em Base64 |

Não compartilhe o arquivo `.env` nem utilize credenciais reais no `.env.example`.

### Executando a aplicação

No Windows, execute `./mvnw.cmd spring-boot:run` no terminal PowerShell.

No Linux ou macOS, execute `./mvnw spring-boot:run`.

Por padrão, a API estará disponível em `http://localhost:8080`. As migrations do Flyway serão executadas na inicialização, desde que o banco esteja configurado corretamente.

## Próximos passos

- Implementar testes unitários com JUnit e Mockito.
- Documentar os endpoints com Swagger/OpenAPI.
- Configurar Docker e pipelines de CI/CD.
- Realizar o deploy da aplicação.

## Status do projeto

Em desenvolvimento. O foco é evoluir a aplicação enquanto aprofundo meus conhecimentos em Java e engenharia de software. Feedbacks e sugestões sobre o código são bem-vindos.
