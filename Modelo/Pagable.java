package Modelo;

import Excepciones.EstadoInvalidoException;

public interface Pagable {
        void registrarPago() throws EstadoInvalidoException;
}
