
package proyectofinal1;

   public class Automovil extends VehiculoTerrestre implements ServicioMantenimiento {
    private double tamanoMaletero;
    private double tanqueCombustibleLitros;
    private double consumoLitrosPor100km;

    public Automovil(String identificador, String modelo, int capacidadPasajeros, double velocidadActual, String tipoNeumatico,
                     double tamanoMaletero, double tanqueCombustibleLitros, double consumoLitrosPor100km) {
        super(identificador, modelo, capacidadPasajeros, velocidadActual, tipoNeumatico);
        this.tamanoMaletero = tamanoMaletero;
        this.tanqueCombustibleLitros = tanqueCombustibleLitros;
        this.consumoLitrosPor100km = consumoLitrosPor100km;
    }

    @Override
    public boolean realizarInspeccion() {
        return tamanoMaletero < 0.5;
    }

    @Override
    public void ejecutarMantenimiento() {
        if (tamanoMaletero < 0.5) {
            tamanoMaletero = 1.0;
        }
    }

    @Override
    public double calcularAutonomia() {
        if (consumoLitrosPor100km <= 0) return 0;
        return (tanqueCombustibleLitros / consumoLitrosPor100km) * 100.0;
    }
}

