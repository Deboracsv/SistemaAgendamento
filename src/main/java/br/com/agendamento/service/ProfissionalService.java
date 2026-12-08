package br.com.agendamento.service;

import br.com.agendamento.dao.EspecialidadeDAO;
import br.com.agendamento.dao.ProfissionalDAO;
import br.com.agendamento.model.Especialidade;
import br.com.agendamento.model.Paciente;
import br.com.agendamento.model.Profissional;

import java.sql.Connection;

public class ProfissionalService {
    private ProfissionalDAO profissionalDAO = new ProfissionalDAO();
    private EspecialidadeDAO especialidadeDAO = new EspecialidadeDAO();

    public boolean validarProfissional(Connection conexao, int id) {
        if (profissionalDAO.buscarProfissionalPorId(conexao, id) == null) {
            return false;

        } else {
            return true;
        }

    }

    public boolean validarEspecialidade(Connection conexao, int id) {
        if (especialidadeDAO.buscarEspecialidadePorId(conexao, id) == null) {
            return false;
        }
        return true;
    }

    public boolean vincularEspecialidade(Connection conexao, int profissionalId, int especialidadeId) {
        if ((validarProfissional(conexao, profissionalId)) && (validarEspecialidade(conexao, especialidadeId)) && (!validarVinculo(conexao, profissionalId, especialidadeId))) {
            return profissionalDAO.adicionarEspecialidade(conexao, profissionalId, especialidadeId);
        }
        return false;
    }

    public boolean validarVinculo(Connection conexao, int idProfissional, int idEspecialidade) {
        for (Especialidade especialidade : profissionalDAO.listarEspecialidades(conexao, idProfissional)) {
            int especialidadeId = especialidade.getId();
            if (especialidadeId == idEspecialidade) {

                return true;
            }

        }
        return false;
    }

    public Profissional buscarProfissionalPorId(Connection conexao, int id) {
        return profissionalDAO.buscarProfissionalPorId(conexao, id);
    }


    public boolean atualizarProfissional(Connection conexao, Profissional profissional) {

        if (validarProfissional(conexao, profissional.getId() )) {
            if ((profissional.getNome().isBlank()) || (profissional.getTelefone().isBlank()) || (profissional.getEmail().isBlank())) {
                return false;
            }
            return profissionalDAO.atualizarCadastro(conexao, profissional);
        }
        return false;
    }
}

