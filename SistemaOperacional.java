package br.inatel.c206.c06.pcmania.model;

public class SistemaOperacional {
    private String nome;
    private int tipo; // bits

    public SistemaOperacional(String nome, int tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    public void mostrarInfo() {
        System.out.println("- SO: " + nome + " (" + tipo + " bits)");
    }
}
