
package proyectofinal1;

    public class IDDuplicadoException extends FlotaException {
    public IDDuplicadoException(String id) {
        super("El identificador '" + id + "' ya existe en la flota.");
    }
}

