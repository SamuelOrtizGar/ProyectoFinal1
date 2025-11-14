
package proyectofinal1;

    public class ScooterElectrico extends VehiculoElectrico implements ServicioMantenimiento {
    private boolean esPlegable;
    private double autonomiaKmFullBattery;

    public ScooterElectrico(String identificador, String modelo, int capacidadPasajeros, double velocidadActual,
                            int nivelBateriaPorcentaje, boolean esPlegable, double autonomiaKmFullBattery) {
        super(identificador, modelo, capacidadPasajeros, velocidadActual, nivelBateriaPorcentaje);
        this.esPlegable = esPlegable;
        this.autonomiaKmFullBattery = autonomiaKmFullBattery;
    }

    @Override
    public boolean realizarInspeccion() {
        return getNivelBateriaPorcentaje() < 20;
    }

    @Override
    public void ejecutarMantenimiento() {
        if (getNivelBateriaPorcentaje() < 20) {
            setNivelBateriaPorcentaje(100);
        }
    }

    @Override
    public double calcularAutonomia() {
        return (getNivelBateriaPorcentaje() / 100.0) * autonomiaKmFullBattery;
    }
}

