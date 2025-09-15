package br.inatel.c206.c06.pcmania.model;

public class Computador {
    private String marca;
    private double preco;
    private SistemaOperacional so;
    private HardwareBasico[] hardwares; // exatamente 3
    private MemoriaUSB brinde;

    public Computador(String marca, double preco, SistemaOperacional so) {
        this.marca = marca;
        this.preco = preco;
        this.so = so;
        this.hardwares = new HardwareBasico[3];
    }

    public void adicionarHardware(HardwareBasico hb, int posicao) {
        if (posicao >= 0 && posicao < hardwares.length) {
            hardwares[posicao] = hb;
        }
    }

    public void setBrinde(MemoriaUSB brinde) { this.brinde = brinde; }

    public double getPreco() { return preco; }

    public void mostrarConfig() {
        System.out.println("=== " + marca + " ===");
        System.out.printf("Preço: R$ %.2f%n", preco);
        so.mostrarInfo();
        System.out.println("- Hardwares:");
        for (HardwareBasico hb : hardwares) {
            if (hb != null) hb.mostrarInfo();
        }
        if (brinde != null) {
            System.out.println("- Brinde:");
            brinde.mostrarInfo();
        }
        System.out.println();
    }
}
