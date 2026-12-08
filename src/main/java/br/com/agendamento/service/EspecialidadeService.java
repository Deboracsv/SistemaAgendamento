package br.com.agendamento.service;

import br.com.agendamento.dao.EspecialidadeDAO;
import br.com.agendamento.dao.ProfissionalDAO;
import br.com.agendamento.model.Especialidade;
import br.com.agendamento.model.Paciente;

import java.sql.Connection;
import java.util.List;

public class EspecialidadeService {
    private EspecialidadeDAO especialidadeDAO = new EspecialidadeDAO();
    private ProfissionalDAO profissionalDAO = new ProfissionalDAO();

    public boolean validarEspecialidade(Connection conexao, int idEspecialidade){
        if (especialidadeDAO.buscarEspecialidadePorId(conexao, idEspecialidade) == null){
            return false;
        }
        return true;
    }

    public boolean cadastrarEspecialidade(Connection conexao, Especialidade especialidade){
        if (especialidade.getNome().isBlank()){
           return false;
        }
        return especialidadeDAO.cadastrarEspecialidade(conexao, especialidade);

    }

    public boolean atualizarEspecialidade(Connection conexao, Especialidade especialidade){
        if (especialidade.getNome().isBlank()){
            return false;
        }
        return especialidadeDAO.atualizarEspecialidade(conexao, especialidade);
    }

    public boolean excluirEspecialidade (Connection conexao, int idEspecialidade){
        if (profissionalDAO.existeVinculoEspecialidade(conexao, idEspecialidade)){

            return false;
        }
        return especialidadeDAO.excluirEspecialidade(conexao, idEspecialidade);
    }

    public Especialidade buscarEspecialidadePorId(Connection conexao, int id) {
        return especialidadeDAO.buscarEspecialidadePorId(conexao, id);
    }

    public List<Especialidade> listarEspecialidade(Connection conexao) {
        return  especialidadeDAO.listarEspecialidades(conexao);
    }

}
