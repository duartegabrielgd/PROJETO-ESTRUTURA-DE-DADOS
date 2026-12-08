
import estruturas.Pilha;
import estruturas.Lista;
import estruturas.Fila;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import modelos.Paciente;
import modelos.Prioridade;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static final String ARQUIVO = "pacientes.txt";

    static Paciente[] pacientes = new Paciente[100];
    static int quantidadePacientes = 0;
    static int proximoId = 1;

    static Pilha<String> historico = new Pilha<>(100);
    static Lista<Paciente> listaPacientes = new Lista<>();
    static Fila<Paciente> filaAtendimento = new Fila<>();

    public static void main(String[] args) {

        carregarPacientes();

        int opcao;

        do {
            mostrarMenu();

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    cadastrarPaciente();
                    break;

                case 2:
                    listarPacientes();
                    break;

                case 3:
                    buscarPaciente();
                    break;

                case 4:
                    ordenarPacientes();
                    break;

                case 5:
                    colocarNaFila();
                    break;

                case 6:
                    atenderProximo();
                    break;

                case 7:
                    mostrarFila();
                    break;

                case 8:
                    listarRecursivamente(0);
                    break;

                case 9:
                    removerPaciente();
                    break;

                case 10:
                    verUltimaOperacao();
                    break;

                case 11:
                    desfazerOperacao();
                    break;

                case 0:
                    salvarPacientes();
                    System.out.println("\nSistema encerrado.");
                    break;

                default:
                    System.out.println("\nOpção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    public static void mostrarMenu() {

        System.out.println("\n======================================");
        System.out.println("       SISTEMA DE ATENDIMENTO");
        System.out.println("======================================");
        System.out.println("1 - Cadastrar paciente");
        System.out.println("2 - Listar pacientes (Lista)");
        System.out.println("3 - Buscar paciente");
        System.out.println("4 - Ordenar pacientes");
        System.out.println("5 - Colocar paciente na fila");
        System.out.println("6 - Atender próximo paciente");
        System.out.println("7 - Mostrar fila de atendimento");
        System.out.println("8 - Listar pacientes (Recursividade)");
        System.out.println("9 - Remover paciente");
        System.out.println("10 - Ver última operação");
        System.out.println("11 - Desfazer última operação");
        System.out.println("0 - Sair");
        System.out.println("======================================");
        System.out.print("Escolha uma opção: ");
    }

    // CADASTRO

    public static void cadastrarPaciente() {

        if (quantidadePacientes >= pacientes.length) {
            System.out.println("\nLimite de pacientes atingido!");
            return;
        }

        System.out.println("\n--- CADASTRO DE PACIENTE ---");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();

        System.out.println("\nPrioridade:");
        System.out.println("1 - Normal");
        System.out.println("2 - Urgente");
        System.out.print("Escolha: ");

        int opcaoPrioridade = scanner.nextInt();
        scanner.nextLine();

        Prioridade prioridade =
                opcaoPrioridade == 2
                ? Prioridade.URGENTE
                : Prioridade.NORMAL;

        Paciente paciente = new Paciente(
                proximoId++,
                nome,
                idade,
                prioridade
        );

        pacientes[quantidadePacientes] = paciente;
        quantidadePacientes++;

        listaPacientes.inserir(paciente);

        historico.empilhar("CADASTRO: " + nome);

        salvarPacientes();

        System.out.println("\nPaciente cadastrado com sucesso!");
    }

    // LISTA

    public static void listarPacientes() {

        System.out.println("\n--- PACIENTES CADASTRADOS ---");

        if (listaPacientes.estaVazia()) {
            System.out.println("Nenhum paciente cadastrado.");
            return;
        }

        listaPacientes.listar();

        System.out.println("Total: " + listaPacientes.tamanho());
    }

    // BUSCA

    public static void buscarPaciente() {

        System.out.println("\n--- BUSCAR PACIENTE ---");

        System.out.print("Digite o nome: ");
        String nomeBusca = scanner.nextLine();

        for (int i = 0; i < quantidadePacientes; i++) {

            if (pacientes[i].getNome()
                    .equalsIgnoreCase(nomeBusca)) {

                // Confirma a presença do objeto na lista própria
                Paciente encontrado =
                        listaPacientes.buscar(pacientes[i]);

                if (encontrado != null) {
                    System.out.println("\nPaciente encontrado:");
                    System.out.println(encontrado);
                    return;
                }
            }
        }

        System.out.println("\nPaciente não encontrado.");
    }

    // ORDENAÇÃO

    public static void ordenarPacientes() {

        System.out.println("\n--- ORDENANDO PACIENTES ---");

        for (int i = 0; i < quantidadePacientes - 1; i++) {

            for (int j = 0; j < quantidadePacientes - 1 - i; j++) {

                if (pacientes[j].getNome()
                        .compareToIgnoreCase(
                                pacientes[j + 1].getNome()) > 0) {

                    Paciente temp = pacientes[j];
                    pacientes[j] = pacientes[j + 1];
                    pacientes[j + 1] = temp;
                }
            }
        }

        reconstruirLista();
        salvarPacientes();

        System.out.println("Pacientes ordenados por nome!");
    }

    // RECONSTRUIR LISTA APÓS ALTERAÇÕES NO ARRAY

    public static void reconstruirLista() {

        listaPacientes = new Lista<>();

        for (int i = 0; i < quantidadePacientes; i++) {
            listaPacientes.inserir(pacientes[i]);
        }
    }

    // FILA FIFO

    public static void colocarNaFila() {

        System.out.println("\n--- COLOCAR NA FILA ---");

        if (quantidadePacientes == 0) {
            System.out.println("Nenhum paciente cadastrado.");
            return;
        }

        listarPacientes();

        System.out.print("\nDigite o ID do paciente: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Paciente paciente = encontrarPacientePorId(id);

        if (paciente == null) {
            System.out.println("Paciente não encontrado.");
            return;
        }

        filaAtendimento.enfileirar(paciente);

        historico.empilhar("ENTROU NA FILA: " + paciente.getNome());

        System.out.println(
                paciente.getNome() + " entrou na fila de atendimento."
        );
    }

    public static void atenderProximo() {

        System.out.println("\n--- ATENDER PRÓXIMO ---");

        if (filaAtendimento.estaVazia()) {
            System.out.println("Não existem pacientes na fila.");
            return;
        }

        Paciente paciente = filaAtendimento.desenfileirar();

        // Verifica se o paciente ainda está cadastrado
        if (encontrarPacientePorId(paciente.getId()) == null) {
            System.out.println(
                    "Paciente removido do cadastro. Entrada ignorada."
            );
            return;
        }

        historico.empilhar("ATENDIMENTO: " + paciente.getNome());

        System.out.println(
                "Agora está sendo atendido: " + paciente.getNome()
        );
    }

    public static void mostrarFila() {

        System.out.println("\n--- FILA DE ATENDIMENTO ---");

        if (filaAtendimento.estaVazia()) {
            System.out.println("Fila vazia.");
            return;
        }

        filaAtendimento.listar();
        System.out.println("Pessoas aguardando: " + filaAtendimento.tamanho());
    }

    // RECURSIVIDADE

    public static void listarRecursivamente(int indice) {

        if (indice == 0) {
            System.out.println("\n--- LISTAGEM RECURSIVA ---");
        }

        if (indice >= quantidadePacientes) {
            if (indice == 0) {
                System.out.println("Nenhum paciente cadastrado.");
            }
            return;
        }

        System.out.println(pacientes[indice]);

        listarRecursivamente(indice + 1);
    }

    // REMOÇÃO

    public static void removerPaciente() {

        System.out.println("\n--- REMOVER PACIENTE ---");

        if (quantidadePacientes == 0) {
            System.out.println("Nenhum paciente cadastrado.");
            return;
        }

        listarPacientes();

        System.out.print("\nDigite o ID do paciente que deseja remover: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        int indice = -1;

        for (int i = 0; i < quantidadePacientes; i++) {
            if (pacientes[i].getId() == id) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            System.out.println("Paciente não encontrado.");
            return;
        }

        Paciente removido = pacientes[indice];

        listaPacientes.remover(removido);

        for (int i = indice; i < quantidadePacientes - 1; i++) {
            pacientes[i] = pacientes[i + 1];
        }

        quantidadePacientes--;
        pacientes[quantidadePacientes] = null;

        historico.empilhar("REMOÇÃO: " + removido.getNome());

        salvarPacientes();

        System.out.println("Paciente removido com sucesso!");
    }

    // BUSCA POR ID

    public static Paciente encontrarPacientePorId(int id) {

        for (int i = 0; i < quantidadePacientes; i++) {

            if (pacientes[i].getId() == id) {
                return pacientes[i];
            }
        }

        return null;
    }

    // PILHA / HISTÓRICO

    public static void desfazerOperacao() {

        String operacao = historico.desempilhar();

        if (operacao == null) {
            System.out.println("\nNão existem operações para desfazer.");
            return;
        }

        System.out.println("\nÚltima operação removida do histórico:");
        System.out.println(operacao);

        System.out.println(
                "A pilha removeu o registro; os dados do cadastro não foram revertidos."
        );
    }

    public static void verUltimaOperacao() {

        String operacao = historico.topo();

        if (operacao == null) {
            System.out.println("\nNenhuma operação registrada.");
            return;
        }

        System.out.println("\nÚltima operação:");
        System.out.println(operacao);
    }

    // SALVAR PACIENTES

    public static void salvarPacientes() {

        try (BufferedWriter escritor =
                     new BufferedWriter(new FileWriter(ARQUIVO))) {

            for (int i = 0; i < quantidadePacientes; i++) {

                Paciente paciente = pacientes[i];

                escritor.write(
                        paciente.getId() + ";"
                        + paciente.getNome() + ";"
                        + paciente.getIdade() + ";"
                        + paciente.getPrioridade()
                );

                escritor.newLine();
            }

        } catch (IOException e) {
            System.out.println(
                    "Erro ao salvar pacientes: " + e.getMessage()
            );
        }
    }

    // CARREGAR PACIENTES

    public static void carregarPacientes() {

        try (BufferedReader leitor =
                     new BufferedReader(new FileReader(ARQUIVO))) {

            String linha;

            while ((linha = leitor.readLine()) != null
                    && quantidadePacientes < pacientes.length) {

                String[] dados = linha.split(";", 4);

                if (dados.length != 4) {
                    continue;
                }

                int id = Integer.parseInt(dados[0]);
                String nome = dados[1];
                int idade = Integer.parseInt(dados[2]);
                Prioridade prioridade = Prioridade.valueOf(dados[3]);

                Paciente paciente =
                        new Paciente(id, nome, idade, prioridade);

                pacientes[quantidadePacientes] = paciente;
                quantidadePacientes++;

                listaPacientes.inserir(paciente);

                if (id >= proximoId) {
                    proximoId = id + 1;
                }
            }

            if (quantidadePacientes > 0) {
                System.out.println(
                        quantidadePacientes + " paciente(s) carregado(s)."
                );
            }

        } catch (IOException e) {
            // O arquivo pode ainda não existir na primeira execução.
        } catch (Exception e) {
            System.out.println(
                    "Erro ao carregar pacientes: " + e.getMessage()
            );
        }
    }
}
