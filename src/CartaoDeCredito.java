import java.util.ArrayList;
import java.util.List;

public class CartaoDeCredito{
    private double limte;
    private double saldo;
    private List<Compras> compras;

    public CartaoDeCredito(double limte) {
        this.limte = limte;
        this.saldo = limte;
        this.compras = new ArrayList<>();
    }

    public boolean lancaCompra(Compras compra){
        if (this.saldo > compra.getValor()){
            this.saldo -= compra.getValor();
            this.compras.add(compra);
            return true;
        }
        return false;
    }

    public double getLimte() {
        return limte;
    }

    public double getSaldo() {
        return saldo;
    }

    public List<Compras> getCompras() {
        return compras;
    }

}
