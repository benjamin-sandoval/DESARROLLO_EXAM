package cl.doggiewalker.model;
import cl.doggiewalker.exception.EstadoInvalidoException;

public enum Estado {
    PENDIENTE, LISTO, ENTREGADO, PAGADO;

    public Estado siguiente() throws EstadoInvalidoException {
        if (this == PENDIENTE) return LISTO;
        if (this == LISTO) return ENTREGADO;
        if (this == ENTREGADO) return PAGADO;
        throw new EstadoInvalidoException("No se puede avanzar desde el estado Pagado.");
    }
}