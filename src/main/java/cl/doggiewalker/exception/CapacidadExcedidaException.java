package cl.doggiewalker.exception;

public class CapacidadExcedidaException extends Exception {
    private String mensaje;

    public CapacidadExcedidaException(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public String getMessage() {
        return mensaje;
    }
}
