import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Informe o valor:");
        double valor = entrada.nextDouble();
        System.out.print("Informe a quantidade de itens:");
        int qtdItem = entrada.nextInt();
        System.out.print("Informe a forma de pagamento:");
        int pagamento = entrada.nextInt();

        Orcamento meuOrcamento = new Orcamento(valor, qtdItem, pagamento);

        System.out.printf("Valor Final: R$ %.2f", meuOrcamento.calcularValorFinal());
    }
}