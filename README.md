# Controle de Gastos

Aplicação web para registrar e administrar receitas e despesas pessoais. Projeto desenvolvido com Java 17, Spring Boot, Spring Data JPA, Thymeleaf, HTMX e banco de dados H2.

## Funcionalidades

- Cadastro de receitas e despesas.
- Listagem dos lançamentos por data (mais recentes primeiro).
- Edição e exclusão de lançamentos.
- Validação de descrição, valor, data e tipo.
- Interface responsiva com alternância entre tema claro e escuro.
- Banco H2 em arquivo no perfil padrão, preservando os dados entre reinicializações.
- Configuração alternativa para PostgreSQL pelo perfil `prod`.

## Requisitos

- Java 17 ou superior.
- Maven (opcional, pois o projeto inclui Maven Wrapper).

## Como executar

No Windows, abra o terminal na pasta do projeto e execute:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux/macOS:

```bash
./mvnw spring-boot:run
```

Acesse: http://localhost:8081

O banco H2 Console fica disponível em http://localhost:8081/h2-console. No perfil padrão, use JDBC URL `jdbc:h2:file:./data/controledegastos`, usuário `sa` e senha em branco.

## PostgreSQL (perfil prod)

Defina as variáveis `DB_URL`, `DB_USERNAME` e `DB_PASSWORD` e ative o perfil `prod` (`SPRING_PROFILES_ACTIVE=prod`). Exemplo de URL JDBC: `jdbc:postgresql://localhost:5432/controledegastos`.

## Docker

```bash
docker build -t controle-de-gastos .
docker run --rm -p 8081:8081 controle-de-gastos
```

O container usa a configuração padrão H2 em arquivo. Para persistir os dados H2 entre recriações do container, monte um volume em `/app/data`. Para usar PostgreSQL, configure as variáveis do perfil `prod`.

## Tecnologias

- Java 17
- Spring Boot 3.5.5
- Spring MVC e Spring Data JPA
- Thymeleaf e HTMX
- H2 (padrão) e PostgreSQL (perfil `prod`)
