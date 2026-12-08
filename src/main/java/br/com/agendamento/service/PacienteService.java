package br.com.agendamento.service;

import br.com.agendamento.dao.AgendamentoDAO;
import br.com.agendamento.dao.PacienteDAO;
import br.com.agendamento.model.Paciente;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class PacienteService {
    private PacienteDAO pacienteDAO = new PacienteDAO();
    private AgendamentoDAO agendamentoDAO = new AgendamentoDAO();

    public  boolean validarPaciente(Connection conexao, int idPaciente){
        if (pacienteDAO.buscarId(conexao, idPaciente) == null){
            return false;
        }
        return true;
    }
    public boolean cadastrarPaciente(Connection conexao, Paciente paciente){
        if ((paciente.getNome().isBlank()) || (paciente.getTelefone().isBlank()) || (paciente.getEmail().isBlank())){
            return false;
        }
        try {
            pacienteDAO.cadastrarPaciente(conexao, paciente);
            return true;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean atualizarPaciente(Connection conexao, Paciente paciente){

       if(validarPaciente(conexao, paciente.getId())){
           if ((paciente.getNome().isBlank()) || (paciente.getTelefone().isBlank()) || (paciente.getEmail().isBlank())){
              return false;
           }
           return pacienteDAO.atualizarPaciente(conexao, paciente);
       }
        return false;
    }

    public boolean validarExclusao(Connection conexao, int idPaciente){
        if (agendamentoDAO.existeAgendamentoPaciente(conexao,idPaciente)){
            return false;
        }
        return pacienteDAO.excluirPaciente(conexao, idPaciente);
    }

    public List<Paciente> listarPacientes(Connection conexao) {
        return  pacienteDAO.listarPacientes(conexao);
    }

    public Paciente buscarPacientePorId(Connection conexao, int id) {
        return pacienteDAO.buscarId(conexao, id);
    }


}
