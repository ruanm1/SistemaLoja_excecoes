package casasBahia;

import java.util.ArrayList;
import java.util.Scanner;

import excecoes.NomeInvalidoException;
import excecoes.PrecoInvalidoException;
import excecoes.CodigoInvalidoException;
import excecoes.CategoriaInvalidaException;

public class Sistema {

    private ArrayList<Produto> produtos;

    public Sistema() {
        this.produtos = new ArrayList<>();
    }

    public void adicionarProduto(Scanner scanner) throws PrecoInvalidoException {
        System.out.println("Digite o nome do produto: ");
        String nome = scanner.nextLine();

        System.out.println("Digite o código: ");
        String codigo = scanner.nextLine();

        System.out.println("Digite o preço do produto: ");
        double preco = scanner.nextDouble();
        scanner.nextLine(); // limpar buffer

        if (preco <= 0) {
            throw new PrecoInvalidoException("O preço precisa ser maior que 0");
        }

        // verifica código duplicado
        for (Produto p : produtos) {
            if (p.getCodigo().equals(codigo)) {
                System.out.println("Código já cadastrado!");
                return;
            }
        }

        System.out.println("Qual o tipo do produto:");
        System.out.println("1 - Móvel");
        System.out.println("2 - Eletro");

        int opcao = scanner.nextInt();
        scanner.nextLine();

        try {
            if (opcao == 1) {
                adicionarMovel(scanner, nome, codigo, preco);
            } else if (opcao == 2) {
                adicionarEletro(scanner, nome, codigo, preco);
            } else {
                System.out.println("Opção inválida!");
            }
        } catch (NomeInvalidoException | CodigoInvalidoException | CategoriaInvalidaException e) {
            System.out.println("Erro ao adicionar produto: " + e.getMessage());
        }
    }

    private void adicionarMovel(Scanner scanner, String nome, String codigo, double preco)
            throws NomeInvalidoException, CodigoInvalidoException, CategoriaInvalidaException {

        System.out.println("Digite o material:");
        String material = scanner.nextLine();

        System.out.println("Digite a categoria (Cozinha, Quarto ou Lavanderia):");
        String categoria = scanner.nextLine();

        if (!categoria.equalsIgnoreCase("Cozinha") &&
            !categoria.equalsIgnoreCase("Quarto") &&
            !categoria.equalsIgnoreCase("Lavanderia")) {
            throw new CategoriaInvalidaException("Categoria inválida!");
        }

        Movel movel = new Movel(codigo, nome, preco, categoria, material);
        produtos.add(movel);
        System.out.println("Produto adicionado com sucesso!");
    }

    private void adicionarEletro(Scanner scanner, String nome, String codigo, double preco)
            throws NomeInvalidoException, CodigoInvalidoException, CategoriaInvalidaException {

        System.out.println("Digite a categoria do eletrodomestico (Cozinha, Quarto ou Lavanderia):");
        String categoriaStr = scanner.nextLine();

        if (!categoriaStr.equalsIgnoreCase("Cozinha") &&
            !categoriaStr.equalsIgnoreCase("Quarto") &&
            !categoriaStr.equalsIgnoreCase("Lavanderia")) {
            throw new CategoriaInvalidaException("Categoria inválida!");
        }

        CategoriaEletro categoriaEletro = null;
        switch (categoriaStr.toLowerCase()) {
            case "cozinha":
                categoriaEletro = CategoriaEletro.COZINHA;
                break;
            case "quarto":
                categoriaEletro = CategoriaEletro.QUARTO;
                break;
            case "lavanderia":
                categoriaEletro = CategoriaEletro.LAVANDERIA;
                break;
        }

        System.out.println("Digite a voltagem:");
        int voltagem = scanner.nextInt();
        scanner.nextLine();

        Eletrodomestico eletro = new Eletrodomestico(codigo, nome, preco, categoriaEletro, voltagem);
        produtos.add(eletro);
        System.out.println("Produto adicionado com sucesso!");
    }

    public void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado!");
        } else {
            for (Produto produto : produtos) {
                System.out.println(produto);
            }
        }
    }

    public Produto buscarProduto(Scanner scanner) {
        System.out.println("Digite o código procurado:");
        String codigoProcurado = scanner.nextLine();

        for (Produto produto : produtos) {
            if (produto.getCodigo().equals(codigoProcurado)) {
                System.out.println("Produto encontrado!");
                System.out.println(produto);
                return produto;
            }
        }
        System.out.println("Produto não encontrado!");
        return null;
    }

    public void removerProduto(Scanner scanner) {
        System.out.println("Digite o código do produto:");
        String codigoProcurado = scanner.nextLine();

        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getCodigo().equals(codigoProcurado)) {
                produtos.remove(i);
                System.out.println("Produto removido com sucesso!");
                return;
            }
        }
        System.out.println("Produto não encontrado!");
    }
}
