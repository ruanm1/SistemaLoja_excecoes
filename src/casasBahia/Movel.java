package casasBahia;

import excecoes.NomeInvalidoException;

public class Movel extends Produto {
    private String categoria;
    private String material;

    public Movel(String codigo, String nome, double preco, String categoria, String material) 
            throws NomeInvalidoException {
        super(codigo, nome, preco); // valida o nome
        this.categoria = categoria;
        this.material = material;
    }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    @Override
    public String toString() {
        return "Móvel: " + getNome() + ", Código: " + getCodigo() + ", Preço: " + getPreco() +
               ", Categoria: " + categoria + ", Material: " + material;
    }
}