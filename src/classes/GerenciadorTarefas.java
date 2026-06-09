package classes;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import enums.Prioridade;
import exceptions.DescricaoInvalidaException;
import exceptions.TarefaNaoEncontradaException;
import interfaces.OperacoesTarefa;

public class GerenciadorTarefas implements OperacoesTarefa {

    private List<Tarefa> tarefas;
    private int proximoId;

    public GerenciadorTarefas() {
        tarefas = new ArrayList<>();
        proximoId = 1;
    }

    @Override
    public void adicionarTarefa(String descricao, Prioridade prioridade)
            throws DescricaoInvalidaException {

        if (descricao == null || descricao.trim().isEmpty()) {
            throw new DescricaoInvalidaException(
                    "A descrição da tarefa não pode estar vazia."
            );
        }

        tarefas.add(
                new Tarefa(
                        proximoId++,
                        descricao,
                        prioridade
                )
        );
    }

    @Override
    public void concluirTarefa(int id)
            throws TarefaNaoEncontradaException {

        Tarefa tarefa = buscarPorId(id);

        if (tarefa == null) {
            throw new TarefaNaoEncontradaException(
                    "Tarefa não encontrada."
            );
        }

        tarefa.concluir();
    }

    @Override
    public void excluirTarefa(int id)
            throws TarefaNaoEncontradaException {

        Tarefa tarefa = buscarPorId(id);

        if (tarefa == null) {
            throw new TarefaNaoEncontradaException(
                    "Tarefa não encontrada."
            );
        }

        tarefas.remove(tarefa);
    }

    @Override
    public void listarPendentes() {

        tarefas.stream()
                .filter(t -> !t.isConcluida())
                .sorted(Comparator.comparing(Tarefa::getPrioridade))
                .forEach(System.out::println);
    }

    private Tarefa buscarPorId(int id) {

        for (Tarefa tarefa : tarefas) {

            if (tarefa.getId() == id) {
                return tarefa;
            }

        }

        return null;
    }
}