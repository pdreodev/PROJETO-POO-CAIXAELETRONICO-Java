public class Pix
{
    private String chave;
    private double limite;

    public Pix(String chave)
    {
        this.chave = chave;
        this.limite = 1000.00; // evitar sequestro
    }

    public boolean transferir(Conta origem, Conta destino, double valor) {

        // verificando se a conta pix está certa e se o lugar para onde vai está válido.
        if (origem == null || destino == null) {
            System.out.println("Conta inválida!");
            return false;
        }
        // verficando se valor é positivo
        if (valor <= 0) {
            System.out.println("Valor inválido!");
            return false;
        }
        // verifcando se valor maior que limite
        if (valor > limite) {
            System.out.println("Valor acima do limite de R$ " + limite);
            return false;
        }
        if (origem.getSaldo() < valor) {
            System.out.println("Saldo insuficiente!");
            return false;
        }

        // Efetuando o pix de fato!
        origem.sacar(valor);
        destino.depositar(valor);
        System.out.println("Pix de R$ " + valor + " realizado com sucesso!");
        System.out.println("Chave transferida: " + chave);
        return true;
    }
        public void setLimite(double limite){
            this.limite = limite;
        }
        public String getChave(){
            return chave;
        }
}
