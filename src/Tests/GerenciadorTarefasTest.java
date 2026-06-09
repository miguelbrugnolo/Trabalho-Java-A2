package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import classes.GerenciadorTarefas;
import enums.Prioridade;
import exceptions.DescricaoInvalidaException;
import exceptions.TarefaNaoEncontradaException;

public class GerenciadorTarefasTest {

    @Test
    void deveAdicionarTarefaValida() {

        GerenciadorTarefas gerenciador = new GerenciadorTarefas();

        assertDoesNotThrow(() ->
                gerenciador.adicionarTarefa(
                        "Estudar Java",
                        Prioridade.ALTA
                )
        );
    }

    @Test
    void deveLancarExcecaoAoAdicionarDescricaoVazia() {

        GerenciadorTarefas gerenciador = new GerenciadorTarefas();

        assertThrows(
                DescricaoInvalidaException.class,
                () -> gerenciador.adicionarTarefa(
                        "",
                        Prioridade.ALTA
                )
        );
    }

    @Test
    void deveLancarExcecaoAoAdicionarDescricaoNula() {

        GerenciadorTarefas gerenciador = new GerenciadorTarefas();

        assertThrows(
                DescricaoInvalidaException.class,
                () -> gerenciador.adicionarTarefa(
                        null,
                        Prioridade.MEDIA
                )
        );
    }

    @Test
    void deveConcluirTarefaExistente() {

        GerenciadorTarefas gerenciador = new GerenciadorTarefas();

        assertDoesNotThrow(() -> {

            gerenciador.adicionarTarefa(
                    "Fazer trabalho",
                    Prioridade.ALTA
            );

            gerenciador.concluirTarefa(1);
        });
    }

    @Test
    void deveLancarExcecaoAoConcluirTarefaInexistente() {

        GerenciadorTarefas gerenciador = new GerenciadorTarefas();

        assertThrows(
                TarefaNaoEncontradaException.class,
                () -> gerenciador.concluirTarefa(999)
        );
    }

    @Test
    void deveExcluirTarefaExistente() {

        GerenciadorTarefas gerenciador = new GerenciadorTarefas();

        assertDoesNotThrow(() -> {

            gerenciador.adicionarTarefa(
                    "Estudar POO",
                    Prioridade.MEDIA
            );

            gerenciador.excluirTarefa(1);
        });
    }

    @Test
    void deveLancarExcecaoAoExcluirTarefaInexistente() {

        GerenciadorTarefas gerenciador = new GerenciadorTarefas();

        assertThrows(
                TarefaNaoEncontradaException.class,
                () -> gerenciador.excluirTarefa(999)
        );
    }

    @Test
    void listarPendentesNaoDeveLancarExcecaoQuandoListaVazia() {

        GerenciadorTarefas gerenciador = new GerenciadorTarefas();

        assertDoesNotThrow(
                gerenciador::listarPendentes
        );
    }

    @Test
    void listarPendentesNaoDeveLancarExcecaoComTarefas() {

        GerenciadorTarefas gerenciador = new GerenciadorTarefas();

        assertDoesNotThrow(() -> {

            gerenciador.adicionarTarefa(
                    "Tarefa 1",
                    Prioridade.ALTA
            );

            gerenciador.adicionarTarefa(
                    "Tarefa 2",
                    Prioridade.BAIXA
            );

            gerenciador.listarPendentes();
        });
    }
}