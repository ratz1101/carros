public class Carro extends Veiculo {

    int ano;
    double valor;
    String cor;

    public Carro(String modelo, String marca, int ano, double valor, String cor) {
        super(modelo, marca);
        this.ano = ano;
        this.valor = valor;
        this.cor = cor;
    }
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Ano: " + ano);
        System.out.println("Valor: " + valor);
        System.out.println("Cor: " + cor);
    }
}
