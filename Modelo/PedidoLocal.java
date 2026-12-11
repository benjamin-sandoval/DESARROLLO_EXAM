package Modelo;

import Excepciones.EstadoInvalidoException;
import Excepciones.ValidacionException;
import java.time.LocalDate;
import java.time.LocalTime;

public class PedidoLocal extends Pedido implements Pagable {
    private String atendidoPor;
    private LocalTime hora;
    private int numeroRetiro;

    public PedidoLocal(String id, LocalDate fecha, Cliente cliente, String producto, int cantidad,
                       double precioUnitario, String metodoPago, String agregado,
                       int cantidadAgregados, double precioAgregado,
                       String atendidoPor, LocalTime hora, int numeroRetiro)
            throws ValidacionException, EstadoInvalidoException {
        super(id, fecha, cliente, producto, cantidad, precioUnitario, metodoPago,
                agregado, cantidadAgregados, precioAgregado);
        setAtendidoPor(atendidoPor);
        setHora(hora);
        setNumeroRetiro(numeroRetiro);
    }

    public String getAtendidoPor() { return atendidoPor; }
    public LocalTime getHora() { return hora; }
    public int getNumeroRetiro() { return numeroRetiro; }

    public void setAtendidoPor(String atendidoPor) throws ValidacionException, EstadoInvalidoException {
        verificarNoPagado();
        if (atendidoPor == null || (!atendidoPor.equals("Socio 1") && !atendidoPor.equals("Socio 2"))) {
            throw new ValidacionException("Atendido por debe ser Socio 1 o Socio 2.");
        }
        this.atendidoPor = atendidoPor;
    }

    public void setHora(LocalTime hora) throws ValidacionException, EstadoInvalidoException {
        verificarNoPagado();
        validarHora(hora);
        this.hora = hora;
    }

    public void setNumeroRetiro(int numeroRetiro) throws ValidacionException, EstadoInvalidoException {
        verificarNoPagado();
        if (numeroRetiro < 1 || numeroRetiro > 99) {
            throw new ValidacionException("El número de retiro debe estar entre 1 y 99.");
        }
        this.numeroRetiro = numeroRetiro;
    }

    @Override
    public double calcularTotal() {
        double subtotal = subtotalNeto();
        double base = subtotal - descuentoFestivo(subtotal) - subtotal * 0.05;
        return Math.round(base * 1.19);
    }
}