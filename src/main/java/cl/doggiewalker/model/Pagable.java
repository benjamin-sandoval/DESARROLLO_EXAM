package cl.doggiewalker.model;

import cl.doggiewalker.exception.EstadoInvalidoException;

public interface Pagable {
        void registrarPago() throws EstadoInvalidoException;
}