
package proyectofinal1;

   public abstract class VehiculoTerrestre extends Vehiculo {
    protected String tipoNeumatico;

    public VehiculoTerrestre(String identificador, String modelo, int capacidadPasajeros, double velocidadActual, String tipoNeumatico) {
        super(identificador, modelo, capacidadPasajeros, velocidadActual);
        this.tipoNeumatico = tipoNeumatico;
    }

    public String getTipoNeumatico() { return tipoNeumatico; }
    public void setTipoNeumatico(String tipoNeumatico) { this.tipoNeumatico = tipoNeumatico; }
} 

