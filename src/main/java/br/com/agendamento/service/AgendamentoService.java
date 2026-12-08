package br.com.agendamento.service;

import br.com.agendamento.dao.AgendamentoDAO;
import br.com.agendamento.dao.PacienteDAO;
import br.com.agendamento.dao.ProfissionalDAO;
import br.com.agendamento.model.Agendamento;
import br.com.agendamento.model.Especialidade;

import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.List;

public class AgendamentoService {
    private PacienteDAO pacienteDAO = new PacienteDAO();
    private ProfissionalDAO profissionalDAO = new ProfissionalDAO();
    private AgendamentoDAO agendamentoDAO = new AgendamentoDAO();

    public boolean validarPaciente(Connection conexao, int idPaciente){
        if (pacienteDAO.buscarId(conexao, idPaciente) == null){
            return false;
        }
        return true;
    }

    public boolean validarProfissional(Connection conexao, int idProfissional){
        if (profissionalDAO.buscarProfissionalPorId(conexao, idProfissional) == null){
            return false;
        }
        return true;
    }

    public boolean validarData(LocalDateTime dataHora){
        if (dataHora.isBefore(LocalDateTime.now())){
            return false;
        }
        return true;
    }

    public boolean validarConflito(Connection conexao, int profissionalId, LocalDateTime dataHora, int idAgendamento){
        if (agendamentoDAO.existeConflito(conexao, profissionalId, dataHora, idAgendamento )){
            return false;
        }
        return true;
    }

    public boolean validarConflitoSemId(Connection conexao, int profissionalId, LocalDateTime dataHora){
        if (agendamentoDAO.existeConflitoSemId(conexao, profissionalId, dataHora)){
            return false;
        }
        return true;
    }

    public boolean cadastrarAgendamento(Connection conexao, Agendamento agendamento) {
        if (validarPaciente(conexao, agendamento.getPaciente().getId()) && validarProfissional(conexao, agendamento.getProfissional().getId())
                && validarData(agendamento.getDataHora()) && validarConflitoSemId(conexao, agendamento.getProfissional().getId(), agendamento.getDataHora())) {

            return agendamentoDAO.cadastrarAgendamento(conexao, agendamento);


        }
        return false;

    }

    public boolean atualizarAgendamento(Connection conexao, Agendamento agendamento){
        if (validarAgendamento(conexao, agendamento.getId()) && validarData(
                agendamento.getDataHora()) &&
                        validarConflito(conexao, agendamento.getProfissional().getId(), agendamento.getDataHora(), agendamento.getId())){
            return agendamentoDAO.atualizarRegistros(conexao, agendamento);

        }
        return false;
    }

    public boolean validarAgendamento(Connection conexao, int idAgendamento){
        return agendamentoDAO.buscarAgendamento(conexao, idAgendamento) != null;

    }


    public boolean cancelarAgendamento(Connection conexao, int idAgendamento){
        if (validarAgendamento(conexao, idAgendamento)) {
            return agendamentoDAO.cancelarAgendamento(conexao, idAgendamento);
        }
        return false;
    }
    public Agendamento buscarAgendamentoPorId(Connection conexao, int id) {
        return agendamentoDAO.buscarAgendamento(conexao, id);
    }

    public List<Agendamento> listarAgendamento(Connection conexao) {
        return  agendamentoDAO.listarAgendamentos(conexao);
    }
}
