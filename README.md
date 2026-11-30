# Grand Hotel – Sistema de Gestão de Reservas

## 1. Descrição do projeto

O Grand Hotel é um sistema de gerenciamento hoteleiro desenvolvido com Java e Spring Boot.

O objetivo do projeto é permitir o gerenciamento de quartos, hóspedes e reservas, facilitando o controle das informações e das operações de um hotel.

O sistema possui uma API REST para operações de cadastro, consulta, atualização e exclusão, além de uma interface web para facilitar a utilização.

## 2. Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- Banco de dados H2
- Maven
- Bean Validation
- Thymeleaf
- HTML e CSS

## 3. Estrutura do sistema

O projeto possui três entidades principais:

### Quarto
Representa os quartos disponíveis no hotel.

Principais atributos:
- ID
- Número
- Descrição
- Tipo
- Capacidade
- Preço da diária
- Status

O número do quarto é único.

### Hóspede
Representa os clientes cadastrados no hotel.

Principais atributos:
- ID
- Nome
- E-mail
- CPF
- Telefone
- Data de cadastro

O e-mail e o CPF são únicos, e a data de cadastro é gerada automaticamente.

### Reserva
Representa as reservas realizadas pelos hóspedes.

Principais atributos:
- ID
- Data de check-in
- Data de check-out
- Valor total
- Status
- Quarto associado
- Hóspede associado

A entidade Reserva relaciona as entidades Quarto e Hóspede.

## 4. Relacionamentos

- Um quarto pode possuir várias reservas.
- Um hóspede pode realizar várias reservas.
- Cada reserva está associada a um quarto e a um hóspede.

Os relacionamentos são implementados com JPA utilizando `@OneToMany` e `@ManyToOne`.

## 5. Regras de negócio

As regras de negócio são implementadas na camada Service.

**Regra 1 – Disponibilidade do quarto**

Um quarto não pode receber uma nova reserva quando estiver em manutenção.

**Regra 2 – Conflito de reservas**

Não é permitido realizar reservas com datas sobrepostas para o mesmo quarto quando já existe uma reserva ativa.

**Regra 3 – Cálculo automático do valor**

O valor total da reserva é calculado automaticamente pelo sistema, multiplicando o número de diárias pelo preço da diária do quarto.

**Regra 4 – Cancelamento de reserva**

Uma reserva só pode ser cancelada antes da data de check-in. Depois do início da hospedagem, o cancelamento não é permitido.

**Regra 5 – Finalização da reserva**

Uma reserva só pode ser finalizada na data do check-out ou depois dela.

**Regra 6 – Alteração de status**

Uma reserva cancelada não pode ser reativada, e uma reserva finalizada não pode ser alterada.

**Regra 7 – Exclusão de quartos e hóspedes**

Um quarto ou hóspede que possua reservas associadas não pode ser excluído.

## 6. Endpoints da API REST

### Quartos – `/quartos`

| Método | Rota | Ação |
|---|---|---|
| POST | `/quartos` | Cadastrar quarto |
| GET | `/quartos` | Listar quartos |
| GET | `/quartos/{id}` | Buscar quarto por ID |
| GET | `/quartos/busca?descricao=texto` | Buscar quarto por descrição |
| PUT | `/quartos/{id}` | Atualizar quarto |
| DELETE | `/quartos/{id}` | Excluir quarto |

### Hóspedes – `/hospedes`

| Método | Rota | Ação |
|---|---|---|
| POST | `/hospedes` | Cadastrar hóspede |
| GET | `/hospedes` | Listar hóspedes |
| GET | `/hospedes/{id}` | Buscar hóspede por ID |
| PUT | `/hospedes/{id}` | Atualizar hóspede |
| DELETE | `/hospedes/{id}` | Excluir hóspede |

### Reservas – `/reservas`

| Método | Rota | Ação |
|---|---|---|
| POST | `/reservas` | Cadastrar reserva |
| GET | `/reservas` | Listar reservas |
| GET | `/reservas/{id}` | Buscar reserva por ID |
| GET | `/reservas/quarto/{quartoId}` | Listar reservas por quarto |
| GET | `/reservas/hospede/{hospedeId}` | Listar reservas por hóspede |
| PATCH | `/reservas/{id}/status` | Atualizar status da reserva |

## 7. Interface web

O sistema também possui páginas HTML desenvolvidas com Thymeleaf, permitindo:

- Visualizar o painel inicial.
- Cadastrar, listar, editar e excluir quartos.
- Cadastrar, listar, editar e excluir hóspedes.
- Cadastrar reservas.
- Visualizar reservas e atualizar seus status.
- Visualizar mensagens de sucesso e erro nas operações.
- Colocar quartos em manutenção e liberá-los para uso.
- Impedir a colocação em manutenção de quartos com reserva ativa para o dia atual.
- Excluir reservas.

## 8. Tratamento de erros e validações

O projeto utiliza DTOs para entrada e saída de dados, evitando a exposição direta das entidades.

São utilizadas validações como:
- `@NotBlank`
- `@NotNull`
- `@Positive`
- `@DecimalMin`
- `@Email`

O tratamento global de exceções é realizado com `@RestControllerAdvice`, permitindo retornar respostas HTTP adequadas para erros como recursos não encontrados, conflitos e regras de negócio.

## 9. Como executar o projeto

### Pré-requisitos

- Java 21 instalado.
- Maven instalado.
- IDE de preferência, como Visual Studio Code ou IntelliJ IDEA.

### Passos

1. Baixe ou clone o repositório.
2. Abra a pasta do projeto no terminal.
3. Execute:

```bash
mvn clean install
```

4. Inicie a aplicação:

```bash
mvn spring-boot:run
```

5. A aplicação estará disponível em:

`http://localhost:8080`

### Banco de dados H2

O projeto utiliza banco de dados H2 em memória.

Acessar o console:

`http://localhost:8080/h2-console`

Configurações:
- JDBC URL: `jdbc:h2:mem:hoteldb`
- Username: `sa`
- Password: deixar em branco.

## 10. Autor

- Nome: Joana Alberti de Lima
