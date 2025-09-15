package br.inatel.c206.c06.pcmania.model;

public class Cliente {
    private String nome;
    private String cpf;
    private Computador[] carrinho;
    private int qtd; // próxima posição livre

    public Cliente(String nome, String cpf, int tamanhoCarrinho) {
        this.nome = nome;
        this.cpf = cpf;
        this.carrinho = new Computador[tamanhoCarrinho];
    }

    public boolean comprar(Computador pc) {
        if (qtd < carrinho.length) {
            carrinho[qtd++] = pc;
            return true;
        }
        System.out.println("Carrinho cheio. Não foi possível adicionar mais PCs.");
        return false;
    }

    public double calcularTotal() {
        double total = 0.0;
        for (int i = 0; i < qtd; i++) {
            total = total + carrinho[i].getPreco();
        }
        return total;
    }

    public void mostrarResumo() {
        System.out.println("\n--- DADOS DO CLIENTE ---");
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);

        System.out.println("\n--- ITENS COMPRADOS ---");
        for (int i = 0; i < qtd; i++) {
            carrinho[i].mostrarConfig();
        }
        System.out.printf("TOTAL: R$ %.2f%n", calcularTotal());
    }

    // Necessário para o helper:
    public Computador[] getCarrinho() { return carrinho; }
}
