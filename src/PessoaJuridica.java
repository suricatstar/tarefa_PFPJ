public class PessoaJuridica extends Pessoas implements IPessoaJuridica {

    private String cnpj;
    private String nomeEmpresa;

    @Override
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    @Override
    public String getCnpj() {
        return this.cnpj;
    }

    @Override
    public void setNomeEmpresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
    }

    @Override
    public String getNomeEmpresa() {
        return this.nomeEmpresa;
    }

    public void exibirDadosPJ() {
        System.out.println("Nome: " + getNome());
        System.out.println("Nome da Empresa: " + getNomeEmpresa());
        System.out.println("CNPJ: " + getCnpj());
    }

}
