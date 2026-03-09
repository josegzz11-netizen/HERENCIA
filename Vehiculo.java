public class Vehiculo {
    private String marca;
    private String modelo;
    private int año;
    private int velocidadMaxima;

    public Vehiculo(String marca, String modelo, int año, int velocidadMaxima) {
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.velocidadMaxima = velocidadMaxima;
    }

    public void arrancar() {
        System.out.println("El vehículo está arrancando.");
    }

    public void detener() {
        System.out.println("El vehículo se está deteniendo.");
    }

    public void acelerar() {
        System.out.println("El vehículo está acelerando.");
    }
}