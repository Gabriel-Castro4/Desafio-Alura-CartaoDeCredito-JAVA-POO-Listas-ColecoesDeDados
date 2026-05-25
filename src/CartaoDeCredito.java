import java.util.Scanner;



public class CartaoDeCredito {

    Scanner scanner = new Scanner(System.in);

    private int limiteDoCartao;

    public int getLimiteDoCartao() {
        return limiteDoCartao;
    }

    public void setLimiteDoCartao(int limiteDoCartao) {
        this.limiteDoCartao = limiteDoCartao;
    }

    /*public int compras() {
        System.out.println("Digite a descrição do produto: ");
        String produto = scanner.next();
        System.out.println("Digite o valor da compra: ");
        compra = scanner.nextInt();
        if (compra > limiteDoCartao){
            System.out.println("Saldo insuficiente");
        }
        historicoDeCompras++;
        System.out.println(getLimiteDoCartao());
        System.out.println(getHistoricoDeCompras());
           return limiteDoCartao - compra;


    }*/
}
