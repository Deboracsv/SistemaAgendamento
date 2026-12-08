package br.com.agendamento.dao;

import br.com.agendamento.model.Especialidade;
import br.com.agendamento.model.Profissional;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfissionalDAO {

    public List<Profissional> listarProfissionais(Connection conexao){
        String sql = "SELECT * FROM profissionais";
        List<Profissional> listarPr = new ArrayList<>();
        try (PreparedStatement stmt  = conexao.prepareStatement(sql); ResultSet resultado = stmt.executeQuery()){

            while (resultado.next()){
                int id = resultado.getInt("id");
                String nome = resultado.getString("nome");
                String telefone = resultado.getString("telefone");
                String email = resultado.getString("email");
                boolean ativo = resultado.getBoolean("ativo");

                Profissional profissional = new Profissional(id, nome, telefone, email, ativo);

                profissional.setEspecialidades(
                        listarEspecialidades(conexao,id));

                listarPr.add(profissional);

            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return listarPr;
    }

    public Profissional buscarProfissionalPorId(Connection conexao, int id){
        String sql = "SELECT * FROM profissionais WHERE id = ?";
        Profissional profissional = null;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setInt(1, id);
            try (ResultSet resultado = stmt.executeQuery()) {
                if (resultado.next()){
                    String nome = resultado.getString("nome");
                    String telefone = resultado.getString("telefone");
                    String email = resultado.getString("email");
                    boolean ativo = resultado.getBoolean("ativo");

                    profissional = new Profissional(id, nome, telefone, email, ativo);
                    profissional.setEspecialidades(
                            listarEspecialidades(conexao, id)
                    );


                }else {
                    return null;
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return profissional;
    }


    public void cadastrarProfissional (Connection conexao, Profissional profissional){
        String sql = "INSERT INTO profissionais (nome, telefone, email, ativo) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            stmt.setString(1, profissional.getNome());
            stmt.setString(2, profissional.getTelefone());
            stmt.setString(3, profissional.getEmail());
            stmt.setBoolean(4, profissional.isAtivo());

            stmt.executeUpdate();

            try (ResultSet resultado = stmt.getGeneratedKeys()){
                if (resultado.next()){
                    int id = resultado.getInt(1);
                    profissional.setId(id);
                }

            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public boolean atualizarCadastro(Connection conexao, Profissional profissional){
        String sql = "UPDATE profissionais SET nome = ?, telefone = ? , email = ?, ativo = ? WHERE id = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)){
            stmt.setString(1, profissional.getNome());
            stmt.setString(2, profissional.getTelefone());
            stmt.setString(3, profissional.getEmail());
            stmt.setBoolean(4,profissional.isAtivo());
            stmt.setInt(5, profissional.getId());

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

    public boolean excluirProfissional(Connection conexao, int id){
        String sql = "DELETE FROM profissionais WHERE id = ?";

        try(PreparedStatement stmt = conexao.prepareStatement(sql)) {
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

    public boolean adicionarEspecialidade(
            Connection conexao, int profissionalId, int especialidadeId) {
        String sql = "INSERT INTO profissional_especialidade (profissional_id , especialidade_id ) VALUES (?,?)";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, profissionalId);
            stmt.setInt(2,especialidadeId);

            int linhasAfetadas = stmt.executeUpdate();

            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public List<Especialidade> listarEspecialidades(
            Connection conexao, int profissionalId) {
        String sql = "SELECT e.id AS especialidade_id, e.nome AS especialidade_nome" +
                " FROM especialidades AS e" +
                " INNER JOIN profissional_especialidade AS pe" +
                " ON e.id = pe.especialidade_id" +
                " WHERE pe.profissional_id = ?";
        List<Especialidade> especialidadesList = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql)){

            stmt.setInt(1,profissionalId);

            try(ResultSet resultado = stmt.executeQuery()) {
                while (resultado.next()){
                    int especialidade_id = resultado.getInt("especialidade_id");
                    String nome_especialidade = resultado.getString("especialidade_nome");

                    Especialidade especialidade = new Especialidade(especialidade_id, nome_especialidade);
                    especialidadesList.add(especialidade);
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return especialidadesList;

    }

    public  boolean existeVinculoEspecialidade(Connection conexao, int idEspecialidade){
        String sql = "SELECT * FROM profissional_especialidade WHERE especialidade_id = ?";
        try(PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idEspecialidade);

            try(ResultSet resultado = stmt.executeQuery();) {
                if (resultado.next()){
                    return true;
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

}
