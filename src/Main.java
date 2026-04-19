//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Transporte t1 = new Moto(300.1 , 1 , true , "RxZ");
        Transporte t2 = new Carro(150.0 , 2 , true , "Gasolina");
        Transporte t3 = new Bus(120.0 , 30 , true , 10);
        Transporte[] transportes = {t1, t2, t3};

        for (Transporte t : transportes) {
            t.describir();

            System.out.println("Tiempo: " + t.calcularTiempo(100));
        }

    }


}
abstract class Transporte {
    private double velocidad;
    private int cantidad;
    private boolean enMovimiento;

    public Transporte(double velocidad, int cantidad, boolean enMovimiento ) {
        this.velocidad = velocidad;
        this.cantidad = cantidad;
        this.enMovimiento = enMovimiento;

    }

    public double getVelocidad() {
        return this.velocidad;
    }

    public int getCantidad() {
        return this.cantidad;
    }

    public boolean isEnMovimiento() {
        return this.enMovimiento;
    }

    public void setVelocidad(double velocidad) {
        this.velocidad = velocidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setEnMovimiento(boolean enMovimiento) {
        this.enMovimiento = enMovimiento;
    }


    public void iniciar() {
        this.enMovimiento = true;
    }

    public void detener() {
        this.enMovimiento = false;
    }

    public void describir() {
        System.out.println("Velocidad: " + getVelocidad());
        System.out.println("Cantidad: " + getCantidad());
        System.out.println("Esta en movimiento ?: " + isEnMovimiento());
    }


    public double calcularTiempo(double distancia) {
       return distancia/velocidad;

    }

}
class Moto extends Transporte {
    private String tipoDecilindrage;

    public Moto(double velocidad, int capacidad, boolean enMovimiento,  String tipoDecilindrage) {
        super(velocidad , capacidad , enMovimiento );
        this.tipoDecilindrage = tipoDecilindrage;
    }

    public String getTipoDecilindrage() {
        return this.tipoDecilindrage;
    }

    public void setTipoDecilindrage( String tipoDecilindrage) {
        this.tipoDecilindrage = tipoDecilindrage;
    }

    @Override
    public void describir() {
        super.describir();
        System.out.println("Tipo de conbustible: " + getTipoDecilindrage());

    }

    @Override
    public double calcularTiempo(double distancia) {
        return (distancia / getVelocidad())*0.5;
    }
}
class Carro extends Transporte{
    private String tipoDeconbustible;

    public Carro(double velocidad , int capacidad , boolean enMovimiento  ,  String tipoDeconbustible){
        super(velocidad , capacidad , enMovimiento);
        this.tipoDeconbustible = tipoDeconbustible;
    }
    public String getTipoDeconbustible(){
        return this.tipoDeconbustible;
    }
    public void setTipoDeconbustible(String tipoDeconbustible){
        this.tipoDeconbustible = tipoDeconbustible;
    }

    @Override
    public void describir(){
        super.describir();
        System.out.println("Tipo de conbustible: " + getTipoDeconbustible());
    }

    @Override
    public double calcularTiempo(double distancia) {
        return (distancia / getVelocidad()) *1.0;
    }
}
class Bus extends Transporte{
    private int numeroDepasajeros;
    public Bus(double velocidad , int capacidad , boolean enMovimiento , int numeroDepasajeros){
        super(velocidad , capacidad , enMovimiento);
        this.numeroDepasajeros = numeroDepasajeros;
    }
    public int getNumeroDepasajeros(){
        return this.numeroDepasajeros;
    }
    public void setNumeroDepasajeros(int numeroDepasajeros){
        this.numeroDepasajeros = numeroDepasajeros;
    }
    @Override
    public void describir(){
        super.describir();
        System.out.println("Numero de pasajeros: " + getNumeroDepasajeros());
    }

    @Override
    public double calcularTiempo(double distancia) {
        return (distancia  / getVelocidad())* 1.5;
    }
}
