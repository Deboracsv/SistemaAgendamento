package br.com.agendamento;
import br.com.agendamento.config.Conexao;
import br.com.agendamento.model.Agendamento;
import br.com.agendamento.model.Especialidade;
import br.com.agendamento.model.Paciente;
import br.com.agendamento.model.Profissional;
import br.com.agendamento.service.AgendamentoService;
import br.com.agendamento.service.EspecialidadeService;
import br.com.agendamento.service.PacienteService;
import br.com.agendamento.service.ProfissionalService;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try (Connection conexao = Conexao.conectar()) {
            System.out.println("Conexão estabelecida com sucesso!");

            ProfissionalService profissionalService = new ProfissionalService();
            EspecialidadeService especialidadeService = new EspecialidadeService();
            PacienteService pacienteService = new PacienteService();
            AgendamentoService agendamentoService = new AgendamentoService();
            Scanner scanner = new Scanner(System.in);



            int opcoes = 0;
            while (opcoes != 5){

                System.out.println("===== SISTEMA DE AGENDAMENTO =====");
                System.out.println("1 - Pacientes");
                System.out.println("2 - Profissionais");
                System.out.println("3 - Especialidades");
                System.out.println("4 - Agendamentos");
                System.out.println("5 - Sair");

                System.out.print("Escolha uma opção: ");
                opcoes = scanner.nextInt();
                scanner.nextLine();


                switch (opcoes) {
                    case 1:
                        System.out.println("===== MENU DE PACIENTES =====");
                        Main.menuPacientes(conexao, pacienteService, scanner);
                        break;

                    case 2:
                        System.out.println("===== MENU DE PROFISSIONAIS =====");
                        Main.menuProfissionais(conexao, profissionalService, scanner);
                        break;


                    case 3:
                        System.out.println("===== MENU DE ESPECIALIDADES =====");
                        Main.menuEspecialidades(conexao, especialidadeService, scanner);
                        break;

                    case 4:
                        System.out.println("===== MENU DE AGENDAMENTOS =====");
                        Main.menuAgendamentos(conexao, agendamentoService, scanner);
                        break;

                    case 5:
                        System.out.println("Encerrando o sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                        break;
                }
            }



        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());

        }

    }

    public static void menuAgendamentos(Connection conexao, AgendamentoService agendamentoService, Scanner scanner) {
        int opcao = 0;
        while (opcao != 4) {
            System.out.println("1 - Buscar agendamento por ID\n" +
                    "2 - Listar agendamentos\n" +
                    "3 - Cancelar agendamento\n"+
                    "4 - Voltar");
            System.out.println("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Digite um numero correspondente.");
                scanner.nextLine();
                continue;
            }



            switch (opcao) {
                case 1:
                    System.out.print("Digite o id: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    Agendamento agendamento = agendamentoService.buscarAgendamentoPorId(conexao, id);

                    if (agendamento == null){
                        System.out.println("Não foi possivel encontrar o agendamento.");
                    }else {
                        System.out.println("Id: " + agendamento.getId());
                        System.out.println("Paciente: " + agendamento.getPaciente().getNome());
                        System.out.println("Profissional: " + agendamento.getProfissional().getNome());
                        System.out.println("Data: " + agendamento.getDataHora());
                        System.out.println("Status: " + agendamento.getStatus());
                    }
                    break;
                case 2:
                    List<Agendamento> agendamentos = agendamentoService.listarAgendamento(conexao);

                    if (agendamentos.isEmpty()){
                        System.out.println("Não foi possivel encontrar nenhum agendamento");
                    }else{
                        for (Agendamento listar : agendamentos){
                            System.out.println("Id: " + listar.getId());
                            System.out.println("Paciente: " + listar.getPaciente().getNome());
                            System.out.println("Profissional: " + listar.getProfissional().getNome());
                            System.out.println("Data: " + listar.getDataHora());
                            System.out.println("Status: " + listar.getStatus());
                        }
                    }
                    break;
                case 3:
                    System.out.print("Digite o id: ");
                    int idCancelar = scanner.nextInt();
                    scanner.nextLine();

                    Agendamento agendamentoCancelar = agendamentoService.buscarAgendamentoPorId(conexao, idCancelar);

                    if (agendamentoCancelar == null){
                        System.out.println("Não foi possivel encontrar o agendamento.");
                    }else {
                        boolean cancelamento = agendamentoService.cancelarAgendamento(conexao, idCancelar);

                        if (cancelamento){
                            System.out.println("Cancelamento efetivado com sucesso");
                        }else {
                            System.out.println("Não foi possiveel cancelar.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Voltando ao menu principal .....");
                    break;

                default:
                    System.out.println("Opção invalida.");
                    break;
            }
        }
    }

    public static void menuEspecialidades(Connection conexao, EspecialidadeService especialidadeService, Scanner scanner) {
        int opcao = 0;
        while (opcao != 3) {
            System.out.println("1 - Buscar especialidade por ID\n" +
                    "2 - Listar especialidades\n" +
                    "3 - Voltar");
            System.out.println("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();
            }catch (InputMismatchException e){
                System.out.println("Digite um numero correspondente.");
                scanner.nextLine();
                continue;
            }



            switch (opcao) {
                case 1:
                    System.out.print("Digite o id: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    Especialidade especialidade = especialidadeService.buscarEspecialidadePorId(conexao, id);

                    if (especialidade == null){
                        System.out.println("Não foi possivel encontrar a especialidade");
                    }else{
                        System.out.println("Id: " + especialidade.getId());
                        System.out.println("Nome: " + especialidade.getNome());
                    }
                    break;
                case 2:
                    List<Especialidade> especialidades = especialidadeService.listarEspecialidade(conexao);
                    if (especialidades.isEmpty()){
                        System.out.println("Nenhuma especialidade cadastrada");
                    }else{
                        for (Especialidade listar : especialidades){
                            System.out.println("Id: " + listar.getId());
                            System.out.println("Nome: " + listar.getNome());
                        }
                    }
                    break;
                case 3:
                    System.out.println("Voltando para o menu principal.");
                    break;
                default:
                    System.out.println("Opção invalida.");
            }

        }
    }

    public static void menuPacientes(Connection conexao, PacienteService pacienteService, Scanner scanner) {
        int opca = 0;
        while (opca != 6) {
            System.out.println("1 - Cadastrar paciente\n" +
                    "2 - Listar pacientes\n" +
                    "3 - Buscar paciente por ID\n" +
                    "4 - Atualizar paciente\n" +
                    "5 - Excluir paciente\n" +
                    "6 - Voltar");
            System.out.println("Escolha uma opção: ");

            try {
                opca = scanner.nextInt();
                scanner.nextLine();
            }catch (InputMismatchException e){
                System.out.println("Digite um numero correspondente.");
                scanner.nextLine();
                continue;
            }



            switch (opca) {
                case 1:
                    System.out.print("Nome do paciente: ");
                    String nome = scanner.nextLine();

                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Data de nascimento YYYY-MM-DD: ");
                    String dataNascimento = scanner.nextLine();

                    LocalDate data;

                    try {
                        data = LocalDate.parse(dataNascimento);
                    } catch (DateTimeParseException e) {
                        System.out.println("Data inválida! Utilize o formato YYYY-MM-DD.");
                        break;
                    }

                    System.out.print("Ativo S/N: ");
                    String ativoScanner = scanner.nextLine();
                    boolean ativo = ativoScanner.equalsIgnoreCase("S");

                    Paciente paciente = new Paciente(nome, telefone, email, data, ativo);

                    boolean retorno = pacienteService.cadastrarPaciente(conexao, paciente);

                    if (retorno) {
                        System.out.println("Cadastro realizado com sucesso.");
                    } else {
                        System.out.println("Não foi possivel realizar o cadastro.");
                    }
                    break;

                case 2:
                    List<Paciente> listar = pacienteService.listarPacientes(conexao);
                    for (Paciente listarPacientes : listar) {
                        System.out.println("Id: " + listarPacientes.getId());
                        System.out.println("Paciente: " + listarPacientes.getNome());
                        System.out.println("Telefone: " + listarPacientes.getTelefone());
                        System.out.println("email: " + listarPacientes.getEmail());
                        System.out.println("Data de nascimento: " + listarPacientes.getDataNascimento());
                        System.out.println("ativo: " + listarPacientes.isAtivo());
                    }
                    if (listar.isEmpty()) {
                        System.out.println("Nenhum paciente cadastrado.");
                    }
                    break;

                case 3:
                    System.out.println("Digite o id: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    Paciente pacienteId = pacienteService.buscarPacientePorId(conexao, id);

                    if (pacienteId == null) {
                        System.out.println("Não foi possivel encontar o paciente.");
                    } else {
                        System.out.println("ID: " + pacienteId.getId());
                        System.out.println("Nome: " + pacienteId.getNome());
                        System.out.println("Telefone: " + pacienteId.getTelefone());
                        System.out.println("Email: " + pacienteId.getEmail());
                        System.out.println("Data de nascimento: " + pacienteId.getDataNascimento());
                        System.out.println("Ativo: " + pacienteId.isAtivo());
                    }
                    break;

                case 4:
                    System.out.println("Digite o id: ");
                    int idP = scanner.nextInt();
                    scanner.nextLine();

                    Paciente idPac = pacienteService.buscarPacientePorId(conexao, idP);

                    if (idPac == null) {
                        System.out.println("Não foi possivel encontar o paciente.");
                    } else {
                        System.out.println("Nome: " + idPac.getNome());

                        System.out.print("Novo nome: ");
                        String novoNome = scanner.nextLine();
                        idPac.setNome(novoNome);

                        System.out.print("Novo telefone: ");
                        String novoTelefone = scanner.nextLine();
                        idPac.setTelefone(novoTelefone);

                        System.out.print("Novo email: ");
                        String novoEmail = scanner.nextLine();
                        idPac.setEmail(novoEmail);

                        System.out.print("Ativo S/N: ");
                        String ativo1 = scanner.nextLine();
                        boolean ativoSt = ativo1.equalsIgnoreCase("S");
                        idPac.setAtivo(ativoSt);

                        boolean retornar = pacienteService.atualizarPaciente(conexao, idPac);
                        if (retornar) {
                            System.out.println("Paciente atualizado com sucesso");
                        } else {
                            System.out.println("Não foi possivel atualizar os dados.");
                        }


                    }
                    break;

                case 5:
                    System.out.println("Digite o id: ");
                    int identificador = scanner.nextInt();
                    scanner.nextLine();

                    Paciente pacienteIdentificador = pacienteService.buscarPacientePorId(conexao, identificador);

                    if (pacienteIdentificador == null) {
                        System.out.println("Não foi possivel encontar o paciente.");
                    } else {
                        System.out.println("Nome: " + pacienteIdentificador.getNome());
                        boolean retornos = pacienteService.validarExclusao(conexao, identificador);

                        if (retornos) {
                            System.out.println("Paciente Excluido");
                        } else {
                            System.out.println("Não foi possivel excluir.");
                        }



                    }
                    break;

                case 6:
                    System.out.println("Voltando ao menu principal ........");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;

            }
        }
    }

    public static void menuProfissionais(Connection conexao, ProfissionalService profissionalService, Scanner scanner) {
        int opcao = 0;
        while (opcao != 3) {
            System.out.println("1 - Buscar profissional por ID\n" +
                    "2 - Atualizar profissional\n" +
                    "3 - Voltar");
            System.out.println("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();
            }catch (InputMismatchException e){
                System.out.println("Digite um numero correspondente.");
                scanner.nextLine();
                continue;
            }



            switch (opcao) {
                case 1:
                    System.out.print("Digite o id: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    Profissional profissional = profissionalService.buscarProfissionalPorId(conexao, id);
                        if (profissional == null){
                            System.out.println("Não foi possivel encontrar o profissional.");
                        }else {
                            System.out.println("Id: " + profissional.getId());
                            System.out.println("Profissional: " + profissional.getNome());
                            System.out.println("Telefone: " + profissional.getTelefone());
                            System.out.println("Email: " + profissional.getEmail());
                            System.out.println("Ativo: " + profissional.isAtivo());

                        }
                        break;

                case 2:
                    System.out.println("Digite o id: ");
                    int idProfissional = scanner.nextInt();
                    scanner.nextLine();

                    Profissional profissional1 = profissionalService.buscarProfissionalPorId(conexao, idProfissional);

                    if (profissional1 == null) {
                        System.out.println("Não foi possivel encontar o profissional.");
                    } else {
                        System.out.println("Nome: " + profissional1.getNome());

                        System.out.print("Novo nome: ");
                        String novoNome = scanner.nextLine();
                        profissional1.setNome(novoNome);

                        System.out.print("Novo telefone: ");
                        String novoTelefone = scanner.nextLine();
                        profissional1.setTelefone(novoTelefone);

                        System.out.print("Novo email: ");
                        String novoEmail = scanner.nextLine();
                        profissional1.setEmail(novoEmail);


                        System.out.print("Ativo S/N: ");
                        String ativo1 = scanner.nextLine();
                        boolean ativoSt = ativo1.equalsIgnoreCase("S");
                        profissional1.setAtivo(ativoSt);

                        boolean retornar = profissionalService.atualizarProfissional(conexao, profissional1);
                        if (retornar) {
                            System.out.println("Profissional atualizado com sucesso");
                        } else {
                            System.out.println("Não foi possivel atualizar os dados.");
                        }

                    }
                    break;

                case 3:
                    System.out.println("Voltando para o menu principal .......");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;

            }
        }

    }
}
