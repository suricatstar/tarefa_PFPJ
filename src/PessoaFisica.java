public class PessoaFisica extends Pessoas implements IPessoaFisica {

    private String cpf;

    @Override
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    @Override
    public String getCpf() {
        return this.cpf;
    }



    public void exibirDadosPF() {
        System.out.println("Nome: " + getNome());
        System.out.println("Idade: " + getIdade());
        System.out.println("CPF: " + getCpf());
    }
}
