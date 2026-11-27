
package com.moveup.app;

public class Exercicio {

    private String nome;
    private int series;
    private String repeticoes;
    private boolean concluido;

    public Exercicio(String nome, int series, String repeticoes) {
        this.nome = nome;
        this.series = series;
        this.repeticoes = repeticoes;
        this.concluido = false;
    }

    public String getNome() {
        return nome;
    }

    public int getSeries() {
        return series;
    }

    public String getRepeticoes() {
        return repeticoes;
    }

    public boolean isConcluido() {
        return concluido;
    }

    public void setConcluido(boolean concluido) {
        this.concluido = concluido;
    }
}
