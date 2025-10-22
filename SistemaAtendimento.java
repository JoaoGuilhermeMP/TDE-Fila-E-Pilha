import java.util.Scanner;

public class SistemaAtendimento {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Fila fila = new Fila();
        Pilha pilha = new Pilha();

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n===== SISTEMA DE ATENDIMENTO =====");
            System.out.println("1 - Adicionar cliente à fila");
            System.out.println("2 - Atender próximo cliente");
            System.out.println("3 - Mostrar fila de atendimento");
            System.out.println("4 - Adicionar solicitação ao histórico");
            System.out.println("5 - Remover solicitação do histórico");
            System.out.println("6 - Mostrar histórico de solicitações");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = lerInteiro(sc);

            if (opcao == 1) {
                String id;
                while (true) {
                    System.out.print("ID do cliente: ");
                    id = sc.nextLine();
                    if (fila.existeId(id)) {
                        System.out.println("Já existe um cliente com esse ID! Digite outro.");
                    } else {
                        break;
                    }
                }

                System.out.print("Nome: ");
                String nome = sc.nextLine();
                System.out.print("Motivo: ");
                String motivo = sc.nextLine();

                Elemento cliente = new Elemento(id);
                cliente.definirCliente(nome, motivo);
                fila.enfileirar(cliente);

            } else if (opcao == 2) {
                Elemento e = fila.desenfileirar();
                if (e != null) {
                    System.out.println("Atendendo cliente:");
                    e.exibirInfoFila();
                }

            } else if (opcao == 3) {
                fila.exibirFila();

            } else if (opcao == 4) {
                String id;
                while (true) {
                    System.out.print("ID da solicitação: ");
                    id = sc.nextLine();
                    if (pilha.existeId(id)) {
                        System.out.println("Já existe uma solicitação com esse ID! Digite outro.");
                    } else {
                        break;
                    }
                }

                System.out.print("Descrição: ");
                String desc = sc.nextLine();
                System.out.print("Data e hora: ");
                String dh = sc.nextLine();

                Elemento solic = new Elemento(id);
                solic.definirSolicitacao(desc, dh);
                pilha.empilhar(solic);

            } else if (opcao == 5) {
                Elemento e = pilha.desempilhar();
                if (e != null) {
                    System.out.println("Removido do histórico:");
                    e.exibirInfoPilha();
                }

            } else if (opcao == 6) {
                pilha.exibirPilha();

            } else if (opcao == 0) {
                System.out.println("Encerrando sistema...");
            } else {
                System.out.println("Opção inválida!");
            }
        }
        sc.close();
    }

    private static int lerInteiro(Scanner sc) {
        int n = -1;
        try {
            String texto = sc.nextLine();
            int resultado = 0;
            int negativo = 0;
            int i = 0;
            if (texto.charAt(0) == '-') {
                negativo = 1;
                i = 1;
            }
            while (i < texto.length()) {
                char c = texto.charAt(i);
                resultado = resultado * 10 + (c - '0');
                i = i + 1;
            }
            if (negativo == 1) resultado = -resultado;
            n = resultado;
        } catch (Exception e) {
            System.out.println("Entrada inválida!");
        }
        return n;
    }
}
