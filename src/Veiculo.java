public class Veiculo {
    String modelo;
    String marca;

    public Veiculo(String modelo, String marca) {
        this.modelo = modelo;
        this.marca = marca;
    }
    public void exibirDados() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Marca: " + marca);
    }
}
