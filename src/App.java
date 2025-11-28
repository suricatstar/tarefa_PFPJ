public class App {
    public static void main(String[] args) {

        PessoaFisica pf = new PessoaFisica();
        pf.setNome("João");
        pf.setIdade(30);
        pf.setCpf("123.456.789-00");

        PessoaJuridica pj = new PessoaJuridica();
        pj.setNome("alex");
        pj.setNomeEmpresa("A Lex Corp");
        pj.setCnpj("12.345.678/0001-99");

        System.out.println("\n=== Pessoa Física ===");
        pf.exibirDadosPF();

        System.out.println("\n=== Pessoa Jurídica ===");
        pj.exibirDadosPJ();
    }
}