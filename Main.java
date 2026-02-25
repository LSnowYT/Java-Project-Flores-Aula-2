public class Main {
    public static void main(String[] args) {

        Carro fusca = new Carro("vermelho", "Fusca", 1980);
        Carro creta = new Carro("prata", "Creta", 2022);

        fusca.acelerar();
        fusca.frear();

        creta.acelerar();
        creta.frear();
    }
}