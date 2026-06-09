package classes;

import java.util.Scanner;

import enums.Prioridade;
import exceptions.DescricaoInvalidaException;
import exceptions.TarefaNaoEncontradaException;

public class SistemaTarefas {

    private Scanner sc;
    private GerenciadorTarefas gerenciador;

    public SistemaTarefas() {
        sc = new Scanner(System.in);
        gerenciador = new GerenciadorTarefas();
    }

    public void executar() {

        int opcao;

        do {

            exibirMenu();

            opcao = sc.nextInt();
            sc.nextLine();

            try {

                switch (opcao) {

                    case 1:
                        adicionarTarefa();
                        break;

                    case 2:
                        concluirTarefa();
                        break;

                    case 3:
                        gerenciador.listarPendentes();
                        break;

                    case 4:
                        excluirTarefa();
                        break;

                    case 0:
                        System.out.println("Sistema encerrado.");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }

            } catch (DescricaoInvalidaException |
                     TarefaNaoEncontradaException e) {

                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);

        sc.close();
    }

    private void exibirMenu() {

        System.out.println("\n===== GERENCIADOR DE TAREFAS =====");
        System.out.println("1 - Adicionar tarefa");
        System.out.println("2 - Concluir tarefa");
        System.out.println("3 - Listar tarefas pendentes");
        System.out.println("4 - Excluir tarefa");
        System.out.println("0 - Sair");
        System.out.print("Escolha: ");
    }

    private void adicionarTarefa()
            throws DescricaoInvalidaException {

        System.out.print("Descrição: ");
        String descricao = sc.nextLine();

        System.out.println("Prioridade:");
        System.out.println("1 - ALTA");
        System.out.println("2 - MEDIA");
        System.out.println("3 - BAIXA");

        int opcaoPrioridade = sc.nextInt();

        Prioridade prioridade;

        switch (opcaoPrioridade) {
            case 1:
                prioridade = Prioridade.ALTA;
                break;
            case 2:
                prioridade = Prioridade.MEDIA;
                break;
            default:
                prioridade = Prioridade.BAIXA;
        }

        gerenciador.adicionarTarefa(descricao, prioridade);

        System.out.println("Tarefa adicionada com sucesso.");
    }

    private void concluirTarefa()
            throws TarefaNaoEncontradaException {

        System.out.print("Informe o ID da tarefa: ");
        int id = sc.nextInt();

        gerenciador.concluirTarefa(id);

        System.out.println("Tarefa concluída.");
    }

    private void excluirTarefa()
            throws TarefaNaoEncontradaException {

        System.out.print("Informe o ID da tarefa: ");
        int id = sc.nextInt();

        gerenciador.excluirTarefa(id);

        System.out.println("Tarefa removida.");
    }
}