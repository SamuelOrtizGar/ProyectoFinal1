
package proyectofinal1;

 public abstract class VehiculoElectrico extends Vehiculo {
    protected int nivelBateriaPorcentaje;

    public VehiculoElectrico(String identificador, String modelo, int capacidadPasajeros, double velocidadActual, int nivelBateriaPorcentaje) {
        super(identificador, modelo, capacidadPasajeros, velocidadActual);
        this.nivelBateriaPorcentaje = Math.max(0, Math.min(100, nivelBateriaPorcentaje));
    }

    public int getNivelBateriaPorcentaje() { return nivelBateriaPorcentaje; }
    public void setNivelBateriaPorcentaje(int nivel) { this.nivelBateriaPorcentaje = Math.max(0, Math.min(100, nivel)); }
}   

