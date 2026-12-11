package Modelo;

import Excepciones.EstadoInvalidoException;
import Excepciones.ValidacionException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

public abstract class Pedido {
    private String id;
    private LocalDate fecha;
    private Estado estado;
    private Cliente cliente;
    private String producto;
    private int cantidad;
    private double precioUnitario;
    private String metodoPago;
    private String agregado;
    private int cantidadAgregados;
    private double precioAgregado;

    public Pedido(String id, LocalDate fecha, Cliente cliente, String producto, int cantidad,
                  double precioUnitario, String metodoPago, String agregado,
                  int cantidadAgregados, double precioAgregado)
            throws ValidacionException, EstadoInvalidoException {
        this.id = id;
        this.estado = Estado.PENDIENTE;
        if (fecha == null) {
            throw new ValidacionException("La fecha del pedido no es válida.");
        }
        this.fecha = fecha;
        if (cliente == null) {
            throw new ValidacionException("El cliente es obligatorio.");
        }
        this.cliente = cliente;
        setProducto(producto);
        this.precioUnitario = precioUnitario;
        setCantidad(cantidad);
        setMetodoPago(metodoPago);
        setCantidadAgregados(cantidadAgregados);
        setAgregado(agregado, precioAgregado);
    }

    public String getId() { return id; }
    public LocalDate getFecha() { return fecha; }
    public Estado getEstado() { return estado; }
    public Cliente getCliente() { return cliente; }
    public String getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }
    public String getMetodoPago() { return metodoPago; }
    public String getAgregado() { return agregado; }
    public int getCantidadAgregados() { return cantidadAgregados; }
    public double getPrecioAgregado() { return precioAgregado; }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    protected void verificarNoPagado() throws EstadoInvalidoException {
        if (estado == Estado.PAGADO) {
            throw new EstadoInvalidoException("No se puede modificar un pedido en estado Pagado.");
        }
    }

    public void setProducto(String producto) throws ValidacionException, EstadoInvalidoException {
        verificarNoPagado();
        String[] productos = {
                "Alimento perro adulto 15 kg",
                "Alimento cachorro 8 kg",
                "Alimento gato adulto 10 kg",
                "Alimento perro senior 15 kg",
                "Alimento perro raza pequeña 7 kg",
                "Alimento gato cachorro 3 kg",
                "Alimento húmedo perro, caja de 12 latas",
                "Alimento húmedo gato, caja de 24 sachets"
        };
        if (!estaEnLista(producto, productos)) {
            throw new ValidacionException("Debe elegir un producto de la lista.");
        }
        this.producto = producto;
    }

    public void setCantidad(int cantidad) throws ValidacionException, EstadoInvalidoException {
        verificarNoPagado();
        if (cantidad < 1 || cantidad > 100) {
            throw new ValidacionException("La cantidad debe estar entre 1 y 100.");
        }
        this.cantidad = cantidad;
    }

    public void setMetodoPago(String metodoPago) throws ValidacionException, EstadoInvalidoException {
        verificarNoPagado();
        if (metodoPago == null || (!metodoPago.equals("Efectivo") && !metodoPago.equals("Tarjeta"))) {
            throw new ValidacionException("El método de pago debe ser Efectivo o Tarjeta.");
        }
        this.metodoPago = metodoPago;
    }

    public void setCantidadAgregados(int cantidadAgregados) throws ValidacionException, EstadoInvalidoException {
        verificarNoPagado();
        if (cantidadAgregados < 0 || cantidadAgregados > 50) {
            throw new ValidacionException("La cantidad de agregados debe estar entre 0 y 50.");
        }
        this.cantidadAgregados = cantidadAgregados;
    }

    public void setAgregado(String agregado, double precioAgregado) throws ValidacionException, EstadoInvalidoException {
        verificarNoPagado();
        String[] agregados = {"Sachet gato", "Sachet perro", "Snack", "Juguete"};
        boolean vacio = (agregado == null || agregado.isEmpty());
        if (cantidadAgregados > 0 && vacio) {
            throw new ValidacionException("Debe elegir un agregado de la lista.");
        }
        if (!vacio && !estaEnLista(agregado, agregados)) {
            throw new ValidacionException("El agregado no está en la lista.");
        }
        this.agregado = agregado;
        this.precioAgregado = precioAgregado;
    }

    public void avanzarEstado() throws EstadoInvalidoException {
        estado = estado.siguiente();
    }

    public void registrarPago() throws EstadoInvalidoException {
        if (estado != Estado.ENTREGADO) {
            throw new EstadoInvalidoException("No se puede registrar el pago antes de Entregado.");
        }
        avanzarEstado();
    }

    protected void validarHora(LocalTime hora) throws ValidacionException {
        if (hora == null) {
            throw new ValidacionException("La hora es obligatoria.");
        }
        LocalTime apertura = LocalTime.of(9, 0);
        LocalTime cierre = LocalTime.of(20, 30);
        if (fecha.getDayOfWeek() == DayOfWeek.SATURDAY) {
            cierre = LocalTime.of(19, 0);
        }
        if (fecha.getDayOfWeek() == DayOfWeek.SUNDAY) {
            cierre = LocalTime.of(14, 0);
        }
        if (hora.isBefore(apertura) || hora.isAfter(cierre)) {
            throw new ValidacionException("La hora indicada está fuera del horario de atención del día.");
        }
    }

    protected boolean estaEnLista(String valor, String[] lista) {
        for (int i = 0; i < lista.length; i++) {
            if (lista[i].equals(valor)) {
                return true;
            }
        }
        return false;
    }

    protected double subtotalNeto() {
        return cantidad * precioUnitario + cantidadAgregados * precioAgregado;
    }

    protected double descuentoFestivo(double subtotal) {
        if (Festivos.esFestivo(fecha)) {
            return subtotal * 0.10;
        }
        return 0;
    }

    public double calcularIva(double base) {
        return base * 0.19;
    }

    public double calcularIva() {
        return calcularIva(subtotalNeto());
    }

    public abstract double calcularTotal();
}