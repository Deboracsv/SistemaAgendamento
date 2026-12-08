package br.com.agendamento.model;

import java.time.LocalDateTime;

public class Agendamento {
    private int id;
    private Paciente paciente;
    private Profissional profissional;
    private LocalDateTime dataHora;
    private String status;

    public Agendamento(Paciente paciente, Profissional profissional, LocalDateTime dataHora, String status) {
        this.paciente = paciente;
        this.profissional = profissional;
        this.dataHora = dataHora;
        this.status = status;
    }

    public Agendamento(int id, Paciente paciente, Profissional profissional, LocalDateTime dataHora, String status) {
        this.id = id;
        this.paciente = paciente;
        this.profissional = profissional;
        this.dataHora = dataHora;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public void setProfissional(Profissional profissional) {
        this.profissional = profissional;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
