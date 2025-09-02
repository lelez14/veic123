public class Garagem {
    public static void main(String[] args) {
        Carro meuCarro = new Carro("Toyota ", "corola ", 4);
        Moto minhaMoto = new Moto ("Bmw ", "S1000rr", 1000);
        System.out.println("-----Ações com o carro-----");
        meuCarro.ligar();
        meuCarro.abrirPortaMala();
        meuCarro.desligar();
        System.out.println("-----Ações da moto-----");
        minhaMoto.ligar();
        minhaMoto.cortarDeGiro();
        minhaMoto.desligar();
    }
}