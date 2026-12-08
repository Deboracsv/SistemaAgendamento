
-- Criação do banco de dados
CREATE DATABASE IF NOT EXISTS sistema_agendamento;

USE sistema_agendamento;

-- Tabela de pacientes
CREATE TABLE pacientes (
                           id INT NOT NULL AUTO_INCREMENT,
                           nome VARCHAR(100) NOT NULL,
                           telefone VARCHAR(20) DEFAULT NULL,
                           data_nascimento DATE DEFAULT NULL,
                           email VARCHAR(150) NOT NULL,
                           ativo TINYINT(1) NOT NULL DEFAULT 1,
                           PRIMARY KEY (id),
                           UNIQUE KEY email (email)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

-- Tabela de profissionais
CREATE TABLE profissionais (
                               id INT NOT NULL AUTO_INCREMENT,
                               nome VARCHAR(100) NOT NULL,
                               telefone VARCHAR(20) DEFAULT NULL,
                               email VARCHAR(150) NOT NULL,
                               ativo TINYINT(1) NOT NULL DEFAULT 1,
                               PRIMARY KEY (id),
                               UNIQUE KEY email (email)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

-- Tabela de especialidades
CREATE TABLE especialidades (
                                id INT NOT NULL AUTO_INCREMENT,
                                nome VARCHAR(100) NOT NULL,
                                PRIMARY KEY (id),
                                UNIQUE KEY nome (nome)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

-- Relacionamento entre profissionais e especialidades
CREATE TABLE profissional_especialidade (
                                            profissional_id INT NOT NULL,
                                            especialidade_id INT NOT NULL,
                                            PRIMARY KEY (profissional_id, especialidade_id),
                                            KEY especialidade_id (especialidade_id),
                                            CONSTRAINT fk_profissional_especialidade_profissional
                                                FOREIGN KEY (profissional_id) REFERENCES profissionais (id),
                                            CONSTRAINT fk_profissional_especialidade_especialidade
                                                FOREIGN KEY (especialidade_id) REFERENCES especialidades (id)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

-- Tabela de agendamentos
CREATE TABLE agendamentos (
                              id INT NOT NULL AUTO_INCREMENT,
                              data_consulta DATETIME NOT NULL,
                              status VARCHAR(30) NOT NULL,
                              paciente_id INT NOT NULL,
                              profissional_id INT NOT NULL,
                              PRIMARY KEY (id),
                              KEY paciente_id (paciente_id),
                              KEY profissional_id (profissional_id),
                              CONSTRAINT fk_agendamentos_paciente
                                  FOREIGN KEY (paciente_id) REFERENCES pacientes (id),
                              CONSTRAINT fk_agendamentos_profissional
                                  FOREIGN KEY (profissional_id) REFERENCES profissionais (id)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;