package interfaces;

import enums.Prioridade;
import exceptions.DescricaoInvalidaException;
import exceptions.TarefaNaoEncontradaException;

public interface OperacoesTarefa {

    void adicionarTarefa(String descricao, Prioridade prioridade)
            throws DescricaoInvalidaException;

    void concluirTarefa(int id)
            throws TarefaNaoEncontradaException;

    void excluirTarefa(int id)
            throws TarefaNaoEncontradaException;

    void listarPendentes();
}