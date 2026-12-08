package br.com.agendamento.dao;

import br.com.agendamento.model.Especialidade;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EspecialidadeDAO {
    public List<Especialidade> listarEspecialidades(Connection conexao) {
        List<Especialidade> especialidades = new ArrayList<>();
        String sql = "SELECT * FROM especialidades";

        try(PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()){
                int id = resultado.getInt("id");
                String nome = resultado.getString("nome");

                Especialidade especialidade = new Especialidade(id,nome);
                especialidades.add(especialidade);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return especialidades;
    }

    public Especialidade buscarEspecialidadePorId(Connection conexao, int id) {
        Especialidade especialidade = null;
        String sql = "SELECT * FROM especialidades WHERE id = ?";

        try(PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try(ResultSet resultado = stmt.executeQuery()){
                if (resultado.next()){
                    int idEspecialidade = resultado.getInt("id");
                    String nome = resultado.getString("nome");

                    especialidade = new Especialidade(idEspecialidade, nome);
                }
            }


        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return especialidade;

    }

    public boolean cadastrarEspecialidade(Connection conexao, Especialidade especialidade) {
        String sql = "INSERT INTO especialidades (nome) VALUES (?)";
        try (PreparedStatement stmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            stmt.setString(1, especialidade.getNome());
            stmt.executeUpdate();

            try (ResultSet resultado = stmt.getGeneratedKeys()){
                if (resultado.next()){
                    int id = resultado.getInt(1);
                    especialidade.setId(id);
                }


            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
        return true;
    }

    public boolean atualizarEspecialidade(Connection conexao, Especialidade especialidade){
        String sql = "UPDATE especialidades SET nome = ? WHERE id = ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setString(1, especialidade.getNome());
            stmt.setInt(2, especialidade.getId());

            int linhasAlteradas = stmt.executeUpdate();

            if (linhasAlteradas > 0){
                return true;
            }else {
                return false;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean excluirEspecialidade(Connection conexao, int id){
        String sql = "DELETE FROM especialidades WHERE id = ?";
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
