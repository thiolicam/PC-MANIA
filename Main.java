package br.inatel.c206.c06.pcmania.app;

import java.util.Scanner;
import br.inatel.c206.c06.pcmania.model.*;
import br.inatel.c206.c06.pcmania.service.ProcessarPedido;

public class Main {

    private static final int MATRICULA = 9664;

    public static void main(String[] args) {
        Cliente cliente = new Cliente("Thiago Campos", "140.745.626-18", 20);

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                mostrarMenu();
                System.out.print("Escolha: ");

                String entrada = sc.nextLine().trim();
                if (entrada.isEmpty()) {
                    System.out.println("[LOG] Nenhuma entrada detectada. Tente novamente.\n");
                    continue;
                }

                int opcao;
                try {
                    opcao = Integer.parseInt(entrada);
                } catch (NumberFormatException e) {
                    System.out.println("[LOG] Entrada inválida (“" + entrada + "”). Digite 0, 1, 2 ou 3.\n");
                    continue;
                }

                if (opcao == 0) {
                    System.out.println("[LOG] Finalizando compra...\n");
                    break;
                }

                boolean adicionou = false;
                switch (opcao) {
                    case 1 -> {
                        Computador pc = criarPromo1();
                        adicionou = cliente.comprar(pc);
                        if (adicionou) {
                            System.out.println("[OK] Promoção 1 adicionada (Apple | R$ " + (int)pc.getPreco() + ").");
                        }
                    }
                    case 2 -> {
                        Computador pc = criarPromo2();
                        adicionou = cliente.comprar(pc);
                        if (adicionou) {
                            System.out.println("[OK] Promoção 2 adicionada (Samsung | R$ " + (int)pc.getPreco() + ").");
                        }
                    }
                    case 3 -> {
                        Computador pc = criarPromo3();
                        adicionou = cliente.comprar(pc);
                        if (adicionou) {
                            System.out.println("[OK] Promoção 3 adicionada (Dell | R$ " + (int)pc.getPreco() + ").");
                        }
                    }
                    default -> {
                        System.out.println("[LOG] Opção inválida: " + opcao + ". Digite 0, 1, 2 ou 3.\n");
                    }
                }

                if (adicionou) {
                    double subtotal = cliente.calcularTotal();
                    System.out.printf("[LOG] Subtotal atual: R$ %.2f%n%n", subtotal);
                }
            }
        }

        // Resumo e envio do pedido
        cliente.mostrarResumo();
        ProcessarPedido.enviar(cliente.getCarrinho());
    }

    private static void mostrarMenu() {
        System.out.println("\n=== PC Mania ===");
        System.out.println("1 - Promoção 1 (Apple)");
        System.out.println("2 - Promoção 2 (Samsung)");
        System.out.println("3 - Promoção 3 (Dell)");
        System.out.println("0 - Finalizar");
    }

    // ===== Montagem das promoções =====
    private static Computador criarPromo1() {
        double preco = MATRICULA; // 9664
        SistemaOperacional so = new SistemaOperacional("macOS Sequoia", 64);
        Computador c = new Computador("Apple", preco, so);
        c.adicionarHardware(new HardwareBasico("Pentium Core i3", 2200), 0);
        c.adicionarHardware(new HardwareBasico("Memória RAM", 8), 1);
        c.adicionarHardware(new HardwareBasico("HD", 500), 2);
        c.setBrinde(new MemoriaUSB("Pen-drive", 16));
        return c;
    }

    private static Computador criarPromo2() {
        // verificação dupla: 9664 + 1234 = 10898 (9664+1000=10664; 10664+234=10898)
        double preco = MATRICULA + 1234; // 10898
        SistemaOperacional so = new SistemaOperacional("Windows 8", 64);
        Computador c = new Computador("Samsung", preco, so);
        c.adicionarHardware(new HardwareBasico("Pentium Core i5", 3370), 0);
        c.adicionarHardware(new HardwareBasico("Memória RAM", 16), 1);
        c.adicionarHardware(new HardwareBasico("HD", 1000), 2);
        c.setBrinde(new MemoriaUSB("Pen-drive", 32));
        return c;
    }

    private static Computador criarPromo3() {
        // verificação dupla: 9664 + 5678 = 15342 (9664+5000=14664; 14664+678=15342)
        double preco = MATRICULA + 5678; // 15342
        SistemaOperacional so = new SistemaOperacional("Windows 10", 64);
        Computador c = new Computador("Dell", preco, so);
        c.adicionarHardware(new HardwareBasico("Pentium Core i7", 4500), 0);
        c.adicionarHardware(new HardwareBasico("Memória RAM", 32), 1);
        c.adicionarHardware(new HardwareBasico("HD", 2000), 2);
        c.setBrinde(new MemoriaUSB("HD Externo", 1024));
        return c;
    }
}
