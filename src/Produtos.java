public class Produtos implements Comparable<Produtos>{
     String nome;
    double valor;

    public Produtos(String nome, double valor) {
        this.nome = nome;
        this.valor = valor;
    }

    @Override
    public String toString() {
        return nome + " - "+ valor;
    }

    //Método exigido pela interface Comparable
    @Override
    public int compareTo(Produtos outroProduto) {
        return Double.compare(valor, outroProduto.valor);
    }

}
