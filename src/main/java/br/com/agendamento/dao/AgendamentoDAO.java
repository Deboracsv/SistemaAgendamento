package br.com.agendamento.dao;

import br.com.agendamento.model.Agendamento;
import br.com.agendamento.model.Paciente;
import br.com.agendamento.model.Profissional;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AgendamentoDAO {
    public boolean cadastrarAgendamento(Connection conexao, Agendamento agendamento)  {
        String sql = "INSERT INTO agendamentos (paciente_id, profissional_id, data_consulta, status) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            stmt.setInt(1, agendamento.getPaciente().getId());
            stmt.setInt(2, agendamento.getProfissional().getId());
            stmt.setTimestamp(3, Timestamp.valueOf(agendamento.getDataHora()));
            stmt.setString(4, agendamento.getStatus());

            int linhasAfetadas = stmt.executeUpdate();

            try (ResultSet resultado = stmt.getGeneratedKeys()){

                if (resultado.next()){
                    int id = resultado.getInt(1);
                    agendamento.setId(id);
                }

            }
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }


    }

    public List<Agendamento> listarAgendamentos (Connection conexao){
        String sql = "SELECT a.id, p.nome AS paciente_nome , p.id AS paciente_id," +
                " pr.id AS profissional_id, pr.nome AS profissional_nome, a.data_consulta, a.status " +
                " FROM agendamentos AS a INNER JOIN pacientes AS p ON a.paciente_id =  p.id" +
                " INNER JOIN profissionais AS pr ON  a.profissional_id = pr.id";

        List<Agendamento> agendamentos = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet resultado = stmt.executeQuery()){

            while (resultado.next()){
                int id = resultado.getInt("id");
                int idPaciente = resultado.getInt("paciente_id");
                String nomePaciente = resultado.getString("paciente_nome");
                String nomeProfissional = resultado.getString("profissional_nome");
                int idProfissional = resultado.getInt("profissional_id");
                LocalDateTime dataConsulta = resultado.getTimestamp("data_consulta").toLocalDateTime();
                String status = resultado.getString("status");

                Paciente paciente = new Paciente(idPaciente, nomePaciente);
                Profissional profissional = new Profissional(idProfissional, nomeProfissional);

                Agendamento agendamento = new Agendamento(id, paciente, profissional, dataConsulta, status);

                agendamentos.add(agendamento);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return agendamentos;
    }

    public Agendamento buscarAgendamento(Connection conexao, int id){
        String sql = "SELECT a.id, p.id AS paciente_id, p.nome AS paciente_nome, " +
                "pr.nome AS profissional_nome, pr.id AS profissional_id, " +
                "a.data_consulta, a.status " +
                "FROM agendamentos AS a " +
                "INNER JOIN pacientes AS p ON a.paciente_id = p.id " +
                "INNER JOIN profissionais AS pr ON a.profissional_id = pr.id " +
                "WHERE a.id = ?";

        Agendamento agendamento = null;

        try(PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);

            try (ResultSet resultado = stmt.executeQuery()){
                if (resultado.next()){
                    int idAgendamento = resultado.getInt("id");
                    int pacienteId = resultado.getInt("paciente_id");
                    String nomePaciente = resultado.getString("paciente_nome");
                    int profissionalId = resultado.getInt("profissional_id");
                    String nomeProfissional = resultado.getString("profissional_nome");
                    LocalDateTime dataConsulta = resultado.getTimestamp("data_consulta").toLocalDateTime();
                    String status = resultado.getString("status");

                    Paciente paciente = new Paciente(pacienteId, nomePaciente);
                    Profissional profissional = new Profissional(profissionalId, nomeProfissional);

                    agendamento = new Agendamento(idAgendamento, paciente, profissional, dataConsulta, status);
                }

            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return agendamento;
    }

    public  boolean atualizarRegistros (Connection conexao, Agendamento agendamento){
        String sql = "UPDATE agendamentos " +
                " SET data_consulta = ?" +
                " WHERE id = ?;";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setTimestamp(1, Timestamp.valueOf(agendamento.getDataHora()));
            stmt.setInt(2,agendamento.getId());
            int linhasAfetadas = stmt.executeUpdate();

            return (linhasAfetadas > 0);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean cancelarAgendamento(Connection conexao, int id){
        String sql = "UPDATE agendamentos SET status = 'CANCELADO' WHERE id = ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setInt(1,id);

            int linhasAfetadas = stmt.executeUpdate();

            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public boolean existeAgendamentoPaciente(Connection conexao, int idPaciente){
        String sql = "SELECT COUNT(*) FROM agendamentos WHERE paciente_id = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setInt(1,idPaciente);

           try (ResultSet resultado = stmt.executeQuery()){
               if (resultado.next()){
                   int resto = resultado.getInt(1);
                   return resto > 0;
               }
           }


        } catch (SQLException e) {
            System.out.println(e.getMessage());

        }
        return false;
    }

    public boolean existeConflito(Connection conexao, int profissionalId, LocalDateTime dataHora, int idAgendamento){
        String sql = "SELECT COUNT(*) FROM agendamentos\n" +
                "WHERE profissional_id = ?\n" +
                "AND data_consulta = ?\n" +
                " AND agendamentos.id <> ? AND status <> 'CANCELADO'";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setInt(1, profissionalId);
            stmt.setTimestamp(2, Timestamp.valueOf(dataHora));

            try (ResultSet resultado = stmt.executeQuery()){
                if (resultado.next()){
                    if (resultado.getInt(1) > 0){
                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
        return false;
    }

    public boolean existeConflitoSemId(Connection conexao, int profissionalId, LocalDateTime dataHora){
        String sql = "SELECT COUNT(*) FROM agendamentos\n" +
                "WHERE profissional_id = ?\n" +
                "AND data_consulta = ?\n" +
                " AND status <> 'CANCELADO'";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setInt(1, profissionalId);
            stmt.setTimestamp(2, Timestamp.valueOf(dataHora));

            try (ResultSet resultado = stmt.executeQuery()){
                if (resultado.next()){
                    if (resultado.getInt(1) > 0){
                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
        return false;
    }
}
