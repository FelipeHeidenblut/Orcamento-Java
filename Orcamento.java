public class Orcamento {
    private double valorBruto;
    private int quantidadeItens;
    private int metodoPagamento;

    // Calcular valor de desconto para quantidade de itens
    public double calcularDescontoQuantidade(){
        double valorDesconto = 0.0;

        if (quantidadeItens >= 5) {
            valorDesconto = valorBruto * 0.05;
        }

        return valorDesconto;
    }

    // Calcular o valor final verificando se existe desconto a vista
    public double calcularValorFinal() {
        int avista = 1;
        double subtotal = valorBruto - calcularDescontoQuantidade();
        double valorFinal = subtotal;

        if (metodoPagamento == 1) {
            valorFinal = subtotal - (subtotal * 0.10);
        }else {
            valorFinal = subtotal;
        }

        return valorFinal;
    }

    // Método para orcamento
    public Orcamento (double valorBruto, int quantidadeItens, int metodoPagamento) {
        this.valorBruto = valorBruto;
        this.quantidadeItens = quantidadeItens;
        this.metodoPagamento = metodoPagamento;
    }
}
