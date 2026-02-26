public class ContaPoupanca extends Conta {
    private double taxaDeJuros = 0.005;

    public ContaPoupanca (Cliente titular)
    {
        super(titular);
    }

    public void renderJuros(){
        double juros = this.saldo * this.taxaDeJuros;
        this.saldo += juros;
        System.out.println("Juros de R$ " + String.format("%.2f", juros) + "renderam na conta " + this.numero);
    }
}
