
package proyectofinal1;

  public class VehiculoNoEncontradoException extends FlotaException {
    public VehiculoNoEncontradoException(String id) {
        super("Vehiculo con ID '" + id + "' no encontrado en la flota.");
    }
}  

