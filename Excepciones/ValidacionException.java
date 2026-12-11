package Excepciones;

public class ValidacionException extends Exception {
    private String mensaje;

    public ValidacionException(String mensaje) {
        super(mensaje);
    }

    @Override
    public String getMessage() {
        return mensaje;
    }


}
