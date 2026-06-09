package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import classes.Tarefa;
import enums.Prioridade;

public class TarefaTest {

    @Test
    void deveCriarTarefaCorretamente() {

        Tarefa tarefa = new Tarefa(
                1,
                "Estudar Java",
                Prioridade.ALTA
        );

        assertEquals(1, tarefa.getId());
        assertEquals("Estudar Java", tarefa.getDescricao());
        assertEquals(Prioridade.ALTA, tarefa.getPrioridade());
    }

    @Test
    void tarefaDeveIniciarComoPendente() {

        Tarefa tarefa = new Tarefa(
                1,
                "Estudar Java",
                Prioridade.MEDIA
        );

        assertFalse(tarefa.isConcluida());
    }

    @Test
    void deveConcluirTarefa() {

        Tarefa tarefa = new Tarefa(
                1,
                "Fazer exercícios",
                Prioridade.BAIXA
        );

        tarefa.concluir();

        assertTrue(tarefa.isConcluida());
    }

    @Test
    void deveRetornarDescricaoCorreta() {

        Tarefa tarefa = new Tarefa(
                1,
                "Entregar trabalho",
                Prioridade.ALTA
        );

        assertEquals(
                "Entregar trabalho",
                tarefa.getDescricao()
        );
    }

    @Test
    void deveRetornarPrioridadeCorreta() {

        Tarefa tarefa = new Tarefa(
                1,
                "Ler documentação",
                Prioridade.MEDIA
        );

        assertEquals(
                Prioridade.MEDIA,
                tarefa.getPrioridade()
        );
    }

    @Test
    void toStringDeveConterDadosDaTarefa() {

        Tarefa tarefa = new Tarefa(
                1,
                "Estudar POO",
                Prioridade.ALTA
        );

        String resultado = tarefa.toString();

        assertTrue(resultado.contains("ID: 1"));
        assertTrue(resultado.contains("Estudar POO"));
        assertTrue(resultado.contains("ALTA"));
        assertTrue(resultado.contains("Pendente"));
    }

    @Test
    void toStringDeveMostrarConcluidaQuandoFinalizada() {

        Tarefa tarefa = new Tarefa(
                1,
                "Estudar JUnit",
                Prioridade.ALTA
        );

        tarefa.concluir();

        String resultado = tarefa.toString();

        assertTrue(resultado.contains("Concluída"));
    }
}