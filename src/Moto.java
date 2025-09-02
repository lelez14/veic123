public class Moto extends Veiculo{
    private int cilindradas;
    public Moto(String marca, String modelo, int cilindradas){
        super(marca, modelo);
        this.cilindradas = cilindradas;
    }
    public void cortarDeGiro(){
        System.out.println("Sua " + marca + " " + modelo + " esta cortando de giro!!!");
    }
}
