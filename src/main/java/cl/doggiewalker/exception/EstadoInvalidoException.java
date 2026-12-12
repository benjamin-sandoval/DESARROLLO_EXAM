package cl.doggiewalker.exception;

public class EstadoInvalidoException extends Exception{
    private String mensaje;

    public EstadoInvalidoException(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public String getMessage() {
        return mensaje;
    }
}
