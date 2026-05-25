import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        CartaoDeCredito user1 = new CartaoDeCredito();
        ArrayList<Produtos> listaDeProdutos = new ArrayList<>();

        System.out.println("Digite o limite do cartão: ");
        user1.setLimiteDoCartao(scan.nextInt());

        for(String escolhaUser = "1"; !escolhaUser.equalsIgnoreCase("0");) {
            if (user1.getLimiteDoCartao() == 0){
                System.out.println("*******************************************");
                System.out.println("Compras realizadas: ");
                Collections.sort(listaDeProdutos);
                System.out.println(listaDeProdutos);
                System.out.println("*******************************************");
                break;
            }
            System.out.println(user1.getLimiteDoCartao());
            System.out.println("Digite o nome do produto: ");
            String nome = scan.next();
            System.out.println("Digite o valor do produto: ");
            int valor = scan.nextInt();
            if (valor > user1.getLimiteDoCartao()){
                System.out.println("Saldo insuficiente");
                System.out.println("*******************************************");
                System.out.println("Compras realizadas: ");
                Collections.sort(listaDeProdutos);
                System.out.println(listaDeProdutos);
                System.out.println("*******************************************");
                System.out.println("Saldo restante: " + user1.getLimiteDoCartao());
                break;
            }
            user1.setLimiteDoCartao(user1.getLimiteDoCartao() - valor);
            Produtos produto1 = new Produtos(nome, valor);
            listaDeProdutos.add(produto1);

            System.out.println("Digite 0 para sair ou 1 para continuar: ");
            escolhaUser = scan.next();
            if (escolhaUser.equals("0")) {
                System.out.println("Compras realizadas: ");
                Collections.sort(listaDeProdutos);
                System.out.println(listaDeProdutos.size());
                System.out.println("*******************************************");
                System.out.println("Compras realizadas: ");
                System.out.println(listaDeProdutos);
                System.out.println("*******************************************");
                System.out.println("Saldo restante: " + user1.getLimiteDoCartao());
            }
        }
    }
}