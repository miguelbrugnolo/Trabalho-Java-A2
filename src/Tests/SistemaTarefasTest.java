package tests;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import org.junit.jupiter.api.Test;

import classes.SistemaTarefas;

public class SistemaTarefasTest {

    @Test
    void deveEncerrarSistemaAoEscolherOpcaoZero() {

        String entrada = "0\n";

        InputStream original = System.in;
        System.setIn(new ByteArrayInputStream(entrada.getBytes()));

        try {
            SistemaTarefas sistema = new SistemaTarefas();

            assertDoesNotThrow(() -> sistema.executar());

        } finally {
            System.setIn(original);
        }
    }

    @Test
    void deveAdicionarTarefaESair() {

        String entrada =
                "1\n" +
                        "Estudar Java\n" +
                        "1\n" +
                        "0\n";

        InputStream original = System.in;
        System.setIn(new ByteArrayInputStream(entrada.getBytes()));

        try {
            SistemaTarefas sistema = new SistemaTarefas();

            assertDoesNotThrow(() -> sistema.executar());

        } finally {
            System.setIn(original);
        }
    }

    @Test
    void deveExibirMensagemParaOpcaoInvalidaESair() {

        String entrada =
                "99\n" +
                        "0\n";

        InputStream original = System.in;
        System.setIn(new ByteArrayInputStream(entrada.getBytes()));

        try {
            SistemaTarefas sistema = new SistemaTarefas();

            assertDoesNotThrow(() -> sistema.executar());

        } finally {
            System.setIn(original);
        }
    }
}