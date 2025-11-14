
package proyectofinal1;

    public class Camioneta extends VehiculoTerrestre implements ServicioMantenimiento {
    private double capacidadCargaKg;
    private double tanqueCombustibleLitros;
    private double consumoLitrosPor100km;

    public Camioneta(String identificador, String modelo, int capacidadPasajeros, double velocidadActual, String tipoNeumatico,
                     double capacidadCargaKg, double tanqueCombustibleLitros, double consumoLitrosPor100km) {
        super(identificador, modelo, capacidadPasajeros, velocidadActual, tipoNeumatico);
        this.capacidadCargaKg = capacidadCargaKg;
        this.tanqueCombustibleLitros = tanqueCombustibleLitros;
        this.consumoLitrosPor100km = consumoLitrosPor100km;
    }

    @Override
    public boolean realizarInspeccion() {
        return capacidadCargaKg > 1000.0;
    }

    @Override
    public void ejecutarMantenimiento() {
        if (capacidadCargaKg > 1000.0) {
            capacidadCargaKg = 500.0;
        }
    }

    @Override
    public double calcularAutonomia() {
        if (consumoLitrosPor100km <= 0) return 0;
        return (tanqueCombustibleLitros / consumoLitrosPor100km) * 100.0;
    }
}

