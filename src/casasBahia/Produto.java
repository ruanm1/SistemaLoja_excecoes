package casasBahia;

import excecoes.NomeInvalidoException;

public class Produto {
    private String codigo;
    private String nome;
    private double preco;

    public Produto(String codigo, String nome, double preco) throws NomeInvalidoException {
        if (nome == null || nome.isEmpty()) {
            throw new NomeInvalidoException("Nome do produto não pode ser vazio.");
        }
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
    }

    public void setNome(String nome) throws NomeInvalidoException {
        if (nome == null || nome.isEmpty()) {
            throw new NomeInvalidoException("Nome do produto não pode ser vazio.");
        }
        this.nome = nome;
    }

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }

    @Override
    public String toString() {
        return "Produto: " + nome + ", Código: " + codigo + ", Preço: " + preco;
    }
}

