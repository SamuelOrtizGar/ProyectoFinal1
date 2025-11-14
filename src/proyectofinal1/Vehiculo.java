
package proyectofinal1;

 public abstract class Vehiculo {
    protected String identificador;
    protected String modelo;
    protected int capacidadPasajeros;
    protected double velocidadActual;

    public Vehiculo(String identificador, String modelo, int capacidadPasajeros, double velocidadActual) {
        this.identificador = identificador;
        this.modelo = modelo;
        this.capacidadPasajeros = capacidadPasajeros;
        this.velocidadActual = velocidadActual;
    }

    public String getIdentificador() { return identificador; }
    public String getModelo() { return modelo; }
    public int getCapacidadPasajeros() { return capacidadPasajeros; }
    public double getVelocidadActual() { return velocidadActual; }
    public void setVelocidadActual(double velocidadActual) { this.velocidadActual = velocidadActual; }

    public String mostrarInfo() {
        return String.format("ID: %s | Modelo: %s | Pasajeros: %d | VelocidadActual: %.2f",
                identificador, modelo, capacidadPasajeros, velocidadActual);
    }

    public abstract double calcularAutonomia();
}   

