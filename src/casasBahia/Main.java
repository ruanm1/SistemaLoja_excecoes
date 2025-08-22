package casasBahia;

import java.util.Scanner;

import excecoes.PrecoInvalidoException;

public class Main {
    public static void main(String[] args) {

        Sistema sistema = new Sistema();
        Scanner scan = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1 - Adicionar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Buscar produto");
            System.out.println("4 - Remover produto");
            System.out.println("5 - Sair");
            System.out.print("Digite sua opção: ");

            opcao = scan.nextInt();
            scan.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    try {
                        sistema.adicionarProduto(scan);
                    } catch (PrecoInvalidoException e) {
                        System.out.println("Erro no preço: " + e.getMessage());
                    }
                    break;

                case 2:
                    sistema.listarProdutos();
                    break;

                case 3:
                    sistema.buscarProduto(scan);
                    break;

                case 4:
                    sistema.removerProduto(scan);
                    break;

                case 5:
                    System.out.println("Saindo do sistema!");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }

        } while (opcao != 5);

        scan.close();
    }
}
