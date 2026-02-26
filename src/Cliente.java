public class Cliente
{
    private String nome;
    private String cpf;

    // Aqui com o metdo construtor, garantimos que o a classe seja iniciada com determinadas características.
    public Cliente(String nome, String cpf)
    {
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getNome() {
        return this.nome;
    }

    public String getCpf(){
        return this.cpf;
    }


}
