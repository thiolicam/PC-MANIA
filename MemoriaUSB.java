package br.inatel.c206.c06.pcmania.model;

public class MemoriaUSB {
    private String nome;
    private int capacidadeGb;

    public MemoriaUSB(String nome, int capacidadeGb) {
        this.nome = nome;
        this.capacidadeGb = capacidadeGb;
    }

    public void mostrarInfo() {
        System.out.println("- " + nome + " de " + capacidadeGb + " GB");
    }
}

