package classes;

import enums.Prioridade;

public class Tarefa {

    private int id;
    private String descricao;
    private Prioridade prioridade;
    private boolean concluida;

    public Tarefa(int id, String descricao, Prioridade prioridade) {
        this.id = id;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.concluida = false;
    }

    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void concluir() {
        concluida = true;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Descrição: " + descricao +
                " | Prioridade: " + prioridade +
                " | Status: " +
                (concluida ? "Concluída" : "Pendente");
    }
}