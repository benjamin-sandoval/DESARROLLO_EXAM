package Modelo;

import Excepciones.EstadoInvalidoException;
import Excepciones.ValidacionException;
import java.time.LocalDate;
import java.time.LocalTime;

public class PedidoDomicilio extends Pedido implements Pagable {
    private String zona;
    private int distanciaKm;
    private LocalTime hora;

    public PedidoDomicilio(String id, LocalDate fecha, Cliente cliente, String producto, int cantidad,
                           double precioUnitario, String metodoPago, String agregado,
                           int cantidadAgregados, double precioAgregado,
                           String zona, int distanciaKm, LocalTime hora)
            throws ValidacionException, EstadoInvalidoException {
        super(id, fecha, cliente, producto, cantidad, precioUnitario, metodoPago,
                agregado, cantidadAgregados, precioAgregado);
        setZona(zona);
        setDistanciaKm(distanciaKm);
        setHora(hora);
    }

    public String getZona() { return zona; }
    public int getDistanciaKm() { return distanciaKm; }
    public LocalTime getHora() { return hora; }

    public void setZona(String zona) throws ValidacionException, EstadoInvalidoException {
        verificarNoPagado();
        String[] zonas = {"Talagante", "Peñaflor", "Isla de Maipo", "Oliveto",
                "Loreto", "Carampangue", "Calera de Tango"};
        if (!estaEnLista(zona, zonas)) {
            throw new ValidacionException("La zona no está en la lista de zonas de reparto.");
        }
        this.zona = zona;
    }

    public void setDistanciaKm(int distanciaKm) throws ValidacionException, EstadoInvalidoException {
        verificarNoPagado();
        if (distanciaKm < 1 || distanciaKm > 60) {
            throw new ValidacionException("La distancia debe estar entre 1 y 60 km.");
        }
        this.distanciaKm = distanciaKm;
    }

    public void setHora(LocalTime hora) throws ValidacionException, EstadoInvalidoException {
        verificarNoPagado();
        validarHora(hora);
        this.hora = hora;
    }

    @Override
    public double calcularTotal() {
        double subtotal = subtotalNeto();
        double base = subtotal - descuentoFestivo(subtotal);
        return Math.round(base * 1.19);
    }
}