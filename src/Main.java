public class Main {

    public static void main(String[] args) {

        Carro c1 = new Carro("Civic", "Honda", 2022, 120000, "Preto");
        Carro c2 = new Carro("Corolla", "Toyota", 2021, 115000, "Branco");
        Carro c3 = new Carro("Gol", "Volkswagen", 2018, 45000, "Prata");

        c1.exibirDados();
        c2.exibirDados();
        c3.exibirDados();

    }
}