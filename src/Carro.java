public class Carro extends Veiculo {
    private int numeroDePortas;
    public Carro(String marca, String modelo, int numeroDePortas){
        super(marca, modelo);
    }
    public void abrirPortaMala(){
        System.out.println("O porta malas do " + modelo + " Foi aberto");
    }
}
