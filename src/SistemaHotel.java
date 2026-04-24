import java.util.Scanner;

public class SistemaHotel {

    private static final int CAPACIDADE_MAXIMA = 10;
    private static Reserva[] reservas      = new Reserva[CAPACIDADE_MAXIMA];
    private static int       totalReservas = 0;
    private static Scanner   scanner       = new Scanner(System.in);

    public static void main(String[] args) {
        exibirBoasVindas();

        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> cadastrarReserva();
                case 2 -> listarReservas();
                case 3 -> buscarPorNome();
                case 4 -> ordenarPorDias();
                case 5 -> System.out.println("\n✔  Encerrando o sistema. Até logo!\n");
                default -> System.out.println("\n⚠  Opção inválida. Tente novamente.\n");
            }

        } while (opcao != 5);

        scanner.close();
    }

    private static void exibirBoasVindas() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE RESERVAS DE HOTEL     ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println("  Capacidade máxima: " + CAPACIDADE_MAXIMA + " reservas\n");
    }

    private static void exibirMenu() {
        System.out.println("══════════════ MENU ══════════════");
        System.out.println("  1. Nova reserva");
        System.out.println("  2. Listar reservas");
        System.out.println("  3. Buscar reserva por nome");
        System.out.println("  4. Ordenar por dias (decrescente)");
        System.out.println("  5. Sair");
        System.out.println("  Reservas cadastradas: " + totalReservas + "/" + CAPACIDADE_MAXIMA);
        System.out.println("══════════════════════════════════");
    }

    private static void cadastrarReserva() {
        System.out.println("\n──── NOVA RESERVA ────");

        if (totalReservas >= CAPACIDADE_MAXIMA) {
            System.out.println("⚠  Capacidade máxima atingida! Não é possível cadastrar mais reservas.\n");
            return;
        }

        System.out.print("Nome do hóspede: ");
        String nome = scanner.nextLine().trim();
        if (nome.isEmpty()) {
            System.out.println("⚠  Nome não pode ser vazio. Cadastro cancelado.\n");
            return;
        }

        String tipoQuarto = escolherTipoQuarto();
        if (tipoQuarto == null) {
            System.out.println("⚠  Tipo de quarto inválido. Cadastro cancelado.\n");
            return;
        }

        int dias = 0;
        boolean diasValidos = false;
        while (!diasValidos) {
            dias = lerInteiro("Número de dias de estadia: ");
            if (dias >= 1) {
                diasValidos = true;
            } else {
                System.out.println("  ⚠  Número de dias deve ser no mínimo 1. Tente novamente.");
            }
        }

        double diaria = 0;
        boolean diariaValida = false;
        while (!diariaValida) {
            diaria = lerDouble("Valor da diária (R$): ");
            if (diaria > 0) {
                diariaValida = true;
            } else {
                System.out.println("  ⚠  O valor da diária deve ser maior que zero. Tente novamente.");
            }
        }

        Reserva novaReserva = new Reserva(nome, tipoQuarto, dias, diaria);
        reservas[totalReservas] = novaReserva;
        totalReservas++;

        System.out.println("\n✔  Reserva cadastrada com sucesso!");
        System.out.println(novaReserva);
        System.out.println();
    }

    private static String escolherTipoQuarto() {
        System.out.println("Tipo de quarto:");
        System.out.println("  1. Standard");
        System.out.println("  2. Luxo");
        System.out.println("  3. Presidencial");

        int opcao = lerInteiro("Escolha (1-3): ");

        return switch (opcao) {
            case 1 -> "Standard";
            case 2 -> "Luxo";
            case 3 -> "Presidencial";
            default -> null;
        };
    }

    private static void listarReservas() {
        System.out.println("\n──── LISTA DE RESERVAS ────");

        if (totalReservas == 0) {
            System.out.println("  Nenhuma reserva cadastrada.\n");
            return;
        }

        System.out.println("  Total: " + totalReservas + " reserva(s)\n");

        for (int i = 0; i < totalReservas; i++) {
            System.out.println("  Reserva #" + (i + 1));
            System.out.println(reservas[i]);
            System.out.println();
        }
    }

    private static void buscarPorNome() {
        System.out.println("\n──── BUSCA POR NOME ────");

        if (totalReservas == 0) {
            System.out.println("  Nenhuma reserva cadastrada.\n");
            return;
        }

        System.out.print("Digite parte do nome a buscar: ");
        String termo = scanner.nextLine().trim().toLowerCase();

        if (termo.isEmpty()) {
            System.out.println("  ⚠  Termo de busca vazio.\n");
            return;
        }

        int encontrados = 0;

        for (int i = 0; i < totalReservas; i++) {
            String nomeAtual = reservas[i].getNomeHospede().toLowerCase();

            if (nomeAtual.contains(termo)) {
                if (encontrados == 0) {
                    System.out.println("\n  Resultado(s) encontrado(s):\n");
                }
                System.out.println(reservas[i]);
                System.out.println();
                encontrados++;
            }
        }

        if (encontrados == 0) {
            System.out.println("  Nenhuma reserva encontrada para \"" + termo + "\".\n");
        } else {
            System.out.println("  " + encontrados + " reserva(s) encontrada(s).\n");
        }
    }

    private static void ordenarPorDias() {
        System.out.println("\n──── ORDENAÇÃO POR DIAS (DECRESCENTE) ────");

        if (totalReservas == 0) {
            System.out.println("  Nenhuma reserva cadastrada.\n");
            return;
        }

        if (totalReservas == 1) {
            System.out.println("  Apenas uma reserva cadastrada — ordenação desnecessária.\n");
            System.out.println(reservas[0]);
            System.out.println();
            return;
        }

        for (int i = 0; i < totalReservas - 1; i++) {
            for (int j = 0; j < totalReservas - 1 - i; j++) {
                if (reservas[j].getNumeroDias() < reservas[j + 1].getNumeroDias()) {
                    // Troca as posições
                    Reserva temp    = reservas[j];
                    reservas[j]     = reservas[j + 1];
                    reservas[j + 1] = temp;
                }
            }
        }

        System.out.println("  ✔  Reservas ordenadas por número de dias (maior → menor):\n");

        for (int i = 0; i < totalReservas; i++) {
            System.out.println("  #" + (i + 1) + " — " + reservas[i].getNumeroDias() + " dia(s)");
            System.out.println(reservas[i]);
            System.out.println();
        }
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                String linha = scanner.nextLine().trim();
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                String linha = scanner.nextLine().trim().replace(",", ".");
                return Double.parseDouble(linha);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠  Entrada inválida. Digite um valor numérico (ex: 250.00 ou 250,00).");
            }
        }
    }
}