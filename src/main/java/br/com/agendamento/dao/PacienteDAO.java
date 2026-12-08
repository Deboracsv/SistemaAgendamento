package br.com.agendamento.dao;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import br.com.agendamento.model.Paciente;

public class PacienteDAO {

    public void cadastrarPaciente(Connection conexao, Paciente paciente) throws SQLException {
        String sql = "INSERT INTO pacientes (nome, telefone, email, data_nascimento, ativo) VALUES(?,?,?,?,?)";
        try (PreparedStatement stmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, paciente.getNome());
            stmt.setString(2, paciente.getTelefone());
            stmt.setString(3, paciente.getEmail());
            stmt.setDate(4, Date.valueOf(paciente.getDataNascimento()));
            stmt.setBoolean(5, paciente.isAtivo());

            stmt.executeUpdate();

            try (ResultSet resultado = stmt.getGeneratedKeys()) {
                if (resultado.next()) {
                    int id = resultado.getInt(1);
                    paciente.setId(id);
                }
            }

        }

    }

    public List<Paciente> listarPacientes(Connection conexao){
        String sql = "SELECT * FROM pacientes";

        List<Paciente> listar = new ArrayList<>();
        try(PreparedStatement stmt = conexao.prepareStatement(sql)) {
            ResultSet resultado = stmt.executeQuery();

            while (resultado.next()){
                int id = resultado.getInt("id");
                String nome = resultado.getString("nome");
                String telefone = resultado.getString("telefone");
                String email = resultado.getString("email");
                LocalDate dataNascimento = resultado.getDate("data_nascimento").toLocalDate();
                boolean ativo = resultado.getBoolean("ativo");

                Paciente paciente = new Paciente(id, nome, telefone, email, dataNascimento, ativo);

                listar.add(paciente);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar os pacientes");
        }
        return listar;
    }

    public Paciente  buscarId (Connection conexao, int id) {
        String sql = "SELECT * FROM pacientes WHERE id = ?";

        Paciente paciente = null;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
           try (ResultSet resultado = stmt.executeQuery()){
               if (resultado.next()) {
                   int pacienteId = resultado.getInt("id");
                   String nomePaciente = resultado.getString("nome");
                   String telefone = resultado.getString("telefone");
                   String email = resultado.getString("email");
                   LocalDate dataNascimento = resultado.getDate("data_nascimento").toLocalDate();
                   boolean ativo = resultado.getBoolean("ativo");

                   paciente = new Paciente(
                           pacienteId, nomePaciente, telefone, email, dataNascimento, ativo);

                   System.out.println("Nome: " + nomePaciente
                   + "\nTelefone: " + telefone + "\nEmail: " + email + "\nData de nascimento: "+ dataNascimento + "\nAtivo: " + ativo);

               } else {
                   return null;
               }
           }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return paciente;
    }

    public boolean atualizarPaciente(Connection conexao, Paciente paciente){
        String sql = "UPDATE  pacientes SET nome =  ?, telefone = ?, email = ?, ativo = ? WHERE id = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setString(1, paciente.getNome());
            stmt.setString(2, paciente.getTelefone());
            stmt.setString(3, paciente.getEmail());
            stmt.setBoolean(4, paciente.isAtivo());
            stmt.setInt(5,paciente.getId());

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;


        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean excluirPaciente(Connection conexao, int id){
        String sql = "DELETE FROM pacientes WHERE  id = ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0){
                return true;
            }else {
                return false;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }


    }

}
