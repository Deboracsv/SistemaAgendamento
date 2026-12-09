<h2 > 🕸 Sistema agendamento </h2>

Aplicação desenvolvida em Java para gerenciamento de agendamentos, pacientes, profissionais e especialidades médicas.

O projeto foi desenvolvido com foco na prática de Programação Orientada a Objetos, acesso a banco de dados com JDBC e organização em camadas.

## 🐝 Tecnologias utilizadas

- Java 21
- MySQL
- JDBC
- Maven
- Git e GitHub

## 🐝 Funcionalidades

- Cadastro, listagem, busca, atualização e exclusão de pacientes.
- Busca e atualização de profissionais.
- Consulta e gerenciamento de especialidades.
- Associação de especialidades aos profissionais.
- Cadastro e consulta de agendamentos.
- Cancelamento de agendamentos.
- Validação de dados.
- Verificação de conflitos de horários.

## 🐝 Arquitetura do projeto

O projeto está organizado em camadas para separar as responsabilidades:

- **Model:** representa as entidades do sistema.
- **DAO:** realiza operações de acesso ao banco de dados.
- **Service:** concentra as regras de negócio e validações.
- **Config:** configura a conexão com o banco de dados.
- **Main:** disponibiliza a interface de interação pelo terminal.

## 🐝 Estrutura de pastas

```text
SistemaAgendamento/
├── database/
│   └── schema.sql
├── src/
│   └── main/
│       └── java/
│           └── br/com/agendamento/
│               ├── config/
│               ├── dao/
│               ├── model/
│               ├── service/
│               └── Main.java
├── pom.xml
└── README.md
```

## 🐝 Banco de dados

O sistema utiliza MySQL, com um banco de dados chamado sistema_agendamento.

A estrutura do banco está disponível no arquivo database/schema.sql, que contém os comandos SQL para criação das tabelas e seus relacionamentos.

A conexão com o banco é realizada por JDBC, utilizando a variável de ambiente DB_PASSWORD para armazenar a senha de acesso.

## 🐝 Como executar o projeto

1. Instale o JDK 21.
2. Instale e inicie o MySQL.
3. Abra o MySQL Workbench e execute o script `database/schema.sql` para criar o banco e suas tabelas.
4. Configure a variável de ambiente `DB_PASSWORD` com a senha do usuário MySQL configurado no projeto.
5. Importe o projeto como um projeto Maven na IDE.
6. Aguarde a resolução das dependências do Maven.
7. Execute a classe `Main.java`.

## ⋆🐝 Autora

Desenvolvido como projeto de estudo e portfólio, com o objetivo de aplicar conhecimentos em Java, JDBC, MySQL, Maven e desenvolvimento orientado a objetos.
