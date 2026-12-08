# Sistema de Agendamento

Aplicação desenvolvida em Java para gerenciamento de agendamentos, pacientes, profissionais e especialidades médicas.

O projeto foi desenvolvido com foco na prática de Programação Orientada a Objetos, acesso a banco de dados com JDBC e organização em camadas.

## Tecnologias utilizadas

- Java 21
- MySQL
- JDBC
- Maven
- Git e GitHub

## Funcionalidades

- Cadastro, listagem, busca, atualização e exclusão de pacientes.
- Busca e atualização de profissionais.
- Consulta e gerenciamento de especialidades.
- Associação de especialidades aos profissionais.
- Cadastro e consulta de agendamentos.
- Cancelamento de agendamentos.
- Validação de dados.
- Verificação de conflitos de horários.

## Arquitetura do projeto

O projeto está organizado em camadas para separar as responsabilidades:

- **Model:** representa as entidades do sistema.
- **DAO:** realiza operações de acesso ao banco de dados.
- **Service:** concentra as regras de negócio e validações.
- **Config:** configura a conexão com o banco de dados.
- **Main:** disponibiliza a interface de interação pelo terminal.

## Estrutura de pastas

```text
src/
└── main/
    └── java/
        └── br/com/agendamento/
            ├── config/
            ├── dao/
            ├── model/
            ├── service/
            └── Main.java
```

## Banco de dados

O sistema utiliza MySQL, com um banco de dados chamado `sistema_agendamento`.

As tabelas foram criadas manualmente utilizando o MySQL Workbench.

A conexão é realizada por JDBC, com a senha armazenada na variável de ambiente `DB_PASSWORD`.

## Como executar o projeto

1. Instale o JDK 21.
2. Instale e inicie o MySQL.
3. Crie o banco de dados `sistema_agendamento`.
4. Crie as tabelas necessárias conforme a estrutura utilizada pelo projeto.
5. Configure a variável de ambiente `DB_PASSWORD` com a senha do MySQL.
6. Importe o projeto como um projeto Maven na IDE.
7. Execute a classe `Main.java`.

## Autora

Desenvolvido como projeto de estudo e portfólio, com o objetivo de aplicar conhecimentos em Java, JDBC, MySQL, Maven e desenvolvimento orientado a objetos.
