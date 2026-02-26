public class ContaCorrente extends Conta{
    private double taxaDeManutencao = 15.90;

    public ContaCorrente(Cliente titular){
        super(titular);
    }

    public void cobrarTaxa(){
        this.saldo += this.taxaDeManutencao;
        System.out.println("Taxa de manutenção de R$ " + taxaDeManutencao + " cobrada da conta " + this.numero);
    }
}
