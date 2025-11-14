
package proyectofinal1;

   import java.util.HashMap;
import java.util.Map;

public class FlotaManager {
    private Map<String, Vehiculo> flota = new HashMap<>();

    public void agregarVehiculo(Vehiculo v) throws IDDuplicadoException {
        if (flota.containsKey(v.getIdentificador())) throw new IDDuplicadoException(v.getIdentificador());
        flota.put(v.getIdentificador(), v);
    }

    public Vehiculo obtenerVehiculo(String id) throws VehiculoNoEncontradoException {
        if (!flota.containsKey(id)) throw new VehiculoNoEncontradoException(id);
        return flota.get(id);
    }

    public void revisarYReparar(ServicioMantenimiento servicio) {
        boolean requiere = servicio.realizarInspeccion();
        if (requiere) {
            System.out.println("Problema detectado. Realizando mantenimiento...");
            servicio.ejecutarMantenimiento();
        } else {
            System.out.println("El vehiculo no requiere mantenimiento.");
        }
    }

    public static void main(String[] args) {
        FlotaManager manager = new FlotaManager();

        try {
            Automovil a = new Automovil("A1", "Sedan", 5, 0, "Radial", 0.3, 40, 6);
            Camioneta c = new Camioneta("C1", "4x4", 2, 0, "AT", 1200, 60, 8);
            ScooterElectrico s = new ScooterElectrico("S1", "Eco", 1, 0, 10, true, 40);

            manager.revisarYReparar(a);
            manager.revisarYReparar(c);
            manager.revisarYReparar(s);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
} 

