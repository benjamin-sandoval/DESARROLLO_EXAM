package Controlador;

import Excepciones.CapacidadExcedidaException;
import Excepciones.EstadoInvalidoException;
import Excepciones.ValidacionException;
import Modelo.Cliente;
import Modelo.Estado;
import Modelo.Pedido;
import Modelo.PedidoDomicilio;
import Modelo.PedidoLocal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ControladorGestorPedido {

    @FXML private TextField txtCodigo;
    @FXML private ComboBox<String> cmbCliente;
    @FXML private TextField txtDireccionCliente;
    @FXML private DatePicker dpFecha;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private ComboBox<String> cmbProducto;
    @FXML private TextField txtCantidad;
    @FXML private ComboBox<String> cmbAgregado;
    @FXML private TextField txtCantidadAgregados;
    @FXML private ComboBox<String> cmbMetodoPago;
    @FXML private ComboBox<String> cmbZona;
    @FXML private TextField txtDistancia;
    @FXML private ComboBox<String> cmbAtendidoPor;
    @FXML private TextField txtNumeroRetiro;
    @FXML private TextField txtHora;
    @FXML private Label lblMensaje;
    @FXML private TextField txtBuscar;
    @FXML private TableView<Pedido> tablaPedidos;
    @FXML private TableColumn<Pedido, String> colCodigo;
    @FXML private TableColumn<Pedido, String> colTipo;
    @FXML private TableColumn<Pedido, String> colCliente;
    @FXML private TableColumn<Pedido, String> colFecha;
    @FXML private TableColumn<Pedido, String> colProducto;
    @FXML private TableColumn<Pedido, String> colEstado;
    @FXML private TableColumn<Pedido, String> colTotal;

    private ArrayList<Pedido> todos = new ArrayList<>();
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private ObservableList<Pedido> lista = FXCollections.observableArrayList();
    private int contador = 1;

    private String[] productos = {
            "Alimento perro adulto 15 kg",
            "Alimento cachorro 8 kg",
            "Alimento gato adulto 10 kg",
            "Alimento perro senior 15 kg",
            "Alimento perro raza pequeña 7 kg",
            "Alimento gato cachorro 3 kg",
            "Alimento húmedo perro, caja de 12 latas",
            "Alimento húmedo gato, caja de 24 sachets"};
    private double[] preciosProductos = {42000, 28000, 35000, 45000, 24000, 15000, 18000, 20000};

    @FXML
    public void initialize() {
        for (int i = 0; i < productos.length; i++) {
            cmbProducto.getItems().add(productos[i]);
        }
        cmbTipo.getItems().add("Domicilio");
        cmbTipo.getItems().add("Local");
        cmbAgregado.getItems().add("Ninguno");
        cmbAgregado.getItems().add("Sachet gato");
        cmbAgregado.getItems().add("Sachet perro");
        cmbAgregado.getItems().add("Snack");
        cmbAgregado.getItems().add("Juguete");
        cmbMetodoPago.getItems().add("Efectivo");
        cmbMetodoPago.getItems().add("Tarjeta");
        cmbZona.getItems().add("Talagante");
        cmbZona.getItems().add("Peñaflor");
        cmbZona.getItems().add("Isla de Maipo");
        cmbZona.getItems().add("Oliveto");
        cmbZona.getItems().add("Loreto");
        cmbZona.getItems().add("Carampangue");
        cmbZona.getItems().add("Calera de Tango");
        cmbAtendidoPor.getItems().add("Socio 1");
        cmbAtendidoPor.getItems().add("Socio 2");

        colCodigo.setCellValueFactory(new PropertyValueFactory<>("id"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colProducto.setCellValueFactory(new PropertyValueFactory<>("producto"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colTipo.setCellValueFactory(datos -> new SimpleStringProperty(tipoDe(datos.getValue())));
        colCliente.setCellValueFactory(datos -> new SimpleStringProperty(datos.getValue().getCliente().getNombre()));
        colTotal.setCellValueFactory(datos -> new SimpleStringProperty("$" + (long) datos.getValue().calcularTotal()));
        tablaPedidos.setItems(lista);

        cargarClientesDePrueba();
        for (int i = 0; i < clientes.size(); i++) {
            cmbCliente.getItems().add(clientes.get(i).getNombre());
        }
        limpiarFormulario();
    }

    // Borrar cuando los clientes vengan de la base de datos
    private void cargarClientesDePrueba() {
        try {
            clientes.add(new Cliente("CLI-0001", "María González", "912345678", "Los Aromos 123, Talagante", "Casa"));
            clientes.add(new Cliente("CLI-0002", "Pedro Rojas", "987654321", "Parcela 5, Peñaflor", "Parcela"));
        } catch (ValidacionException e) {
            mostrarMensaje(e.getMessage());
        }
    }

    @FXML
    private void cambiarTipo() {
        String tipo = cmbTipo.getValue();
        boolean esDomicilio = "Domicilio".equals(tipo);
        boolean esLocal = "Local".equals(tipo);
        cmbZona.setDisable(!esDomicilio);
        txtDistancia.setDisable(!esDomicilio);
        cmbAtendidoPor.setDisable(!esLocal);
        txtNumeroRetiro.setDisable(!esLocal);
    }

    @FXML
    private void seleccionarCliente() {
        Cliente c = buscarCliente(cmbCliente.getValue());
        if (c != null) {
            txtDireccionCliente.setText(c.getDireccion());
        }
    }

    @FXML
    private void guardarPedido() {
        try {
            Pedido p = construirPedido(siguienteCodigo());
            verificarCupos(p);
            todos.add(p);
            contador++;
            cargarLista();
            limpiarFormulario();
            mostrarMensaje("Pedido " + p.getId() + " guardado correctamente.");
        } catch (ValidacionException e) {
            mostrarMensaje(e.getMessage());
        } catch (CapacidadExcedidaException e) {
            mostrarMensaje(e.getMessage());
        } catch (EstadoInvalidoException e) {
            mostrarMensaje(e.getMessage());
        }
    }

    @FXML
    private void actualizarPedido() {
        Pedido seleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un pedido de la tabla para actualizar.");
            return;
        }
        if (estaPagado(seleccionado)) {
            mostrarMensaje("No se puede modificar un pedido en estado Pagado.");
            return;
        }
        try {
            Pedido nuevo = construirPedido(seleccionado.getId());
            int posicion = todos.indexOf(seleccionado);
            todos.set(posicion, nuevo);
            cargarLista();
            limpiarFormulario();
            mostrarMensaje("Pedido " + nuevo.getId() + " actualizado correctamente.");
        } catch (ValidacionException e) {
            mostrarMensaje(e.getMessage());
        } catch (EstadoInvalidoException e) {
            mostrarMensaje(e.getMessage());
        }
    }

    @FXML
    private void eliminarPedido() {
        Pedido seleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un pedido de la tabla para eliminar.");
            return;
        }
        if (estaPagado(seleccionado)) {
            mostrarMensaje("No se puede eliminar un pedido en estado Pagado.");
            return;
        }
        todos.remove(seleccionado);
        cargarLista();
        limpiarFormulario();
        mostrarMensaje("Pedido " + seleccionado.getId() + " eliminado.");
    }

    @FXML
    private void avanzarEstado() {
        Pedido seleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un pedido de la tabla.");
            return;
        }
        try {
            seleccionado.avanzarEstado();
            tablaPedidos.refresh();
            mostrarMensaje("Pedido " + seleccionado.getId() + " ahora está " + seleccionado.getEstado() + ".");
        } catch (EstadoInvalidoException e) {
            mostrarMensaje(e.getMessage());
        }
    }

    @FXML
    private void registrarPago() {
        Pedido seleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un pedido de la tabla.");
            return;
        }
        try {
            seleccionado.registrarPago();
            tablaPedidos.refresh();
            mostrarMensaje("Pago del pedido " + seleccionado.getId() + " registrado.");
        } catch (EstadoInvalidoException e) {
            mostrarMensaje(e.getMessage());
        }
    }

    @FXML
    private void verDetalle() {
        Pedido seleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un pedido de la tabla para ver el detalle.");
            return;
        }
        mostrarMensaje("Detalle: " + seleccionado.getId() + " - Total $" + (long) seleccionado.calcularTotal());
    }

    @FXML
    private void limpiarFormulario() {
        cmbCliente.setValue(null);
        txtDireccionCliente.clear();
        dpFecha.setValue(LocalDate.now());
        cmbTipo.setValue(null);
        cmbProducto.setValue(null);
        txtCantidad.clear();
        cmbAgregado.setValue("Ninguno");
        txtCantidadAgregados.setText("0");
        cmbMetodoPago.setValue(null);
        cmbZona.setValue(null);
        txtDistancia.clear();
        cmbAtendidoPor.setValue(null);
        txtNumeroRetiro.clear();
        txtHora.clear();
        tablaPedidos.getSelectionModel().clearSelection();
        txtCodigo.setText(siguienteCodigo());
        cambiarTipo();
    }

    @FXML
    private void seleccionarPedido() {
        Pedido p = tablaPedidos.getSelectionModel().getSelectedItem();
        if (p == null) {
            return;
        }
        txtCodigo.setText(p.getId());
        cmbCliente.setValue(p.getCliente().getNombre());
        txtDireccionCliente.setText(p.getCliente().getDireccion());
        dpFecha.setValue(p.getFecha());
        cmbProducto.setValue(p.getProducto());
        txtCantidad.setText(String.valueOf(p.getCantidad()));
        if (p.getAgregado() == null || p.getAgregado().isEmpty()) {
            cmbAgregado.setValue("Ninguno");
        } else {
            cmbAgregado.setValue(p.getAgregado());
        }
        txtCantidadAgregados.setText(String.valueOf(p.getCantidadAgregados()));
        cmbMetodoPago.setValue(p.getMetodoPago());
        if (p instanceof PedidoDomicilio) {
            PedidoDomicilio d = (PedidoDomicilio) p;
            cmbTipo.setValue("Domicilio");
            cmbZona.setValue(d.getZona());
            txtDistancia.setText(String.valueOf(d.getDistanciaKm()));
            txtHora.setText(d.getHora().toString());
        } else {
            PedidoLocal l = (PedidoLocal) p;
            cmbTipo.setValue("Local");
            cmbAtendidoPor.setValue(l.getAtendidoPor());
            txtNumeroRetiro.setText(String.valueOf(l.getNumeroRetiro()));
            txtHora.setText(l.getHora().toString());
        }
        cambiarTipo();
    }

    @FXML
    private void buscar() {
        String texto = txtBuscar.getText().trim().toLowerCase();
        lista.clear();
        for (int i = 0; i < todos.size(); i++) {
            Pedido p = todos.get(i);
            if (p.getId().toLowerCase().contains(texto)
                    || p.getCliente().getNombre().toLowerCase().contains(texto)
                    || p.getEstado().toString().toLowerCase().contains(texto)) {
                lista.add(p);
            }
        }
    }

    private Pedido construirPedido(String id) throws ValidacionException, EstadoInvalidoException {
        Cliente cliente = buscarCliente(cmbCliente.getValue());
        if (cliente == null) {
            throw new ValidacionException("Debe seleccionar un cliente.");
        }
        if (dpFecha.getValue() == null) {
            throw new ValidacionException("La fecha del pedido debe ser una fecha válida.");
        }
        if (cmbTipo.getValue() == null) {
            throw new ValidacionException("Debe seleccionar el tipo de pedido.");
        }
        if (cmbProducto.getValue() == null) {
            throw new ValidacionException("Debe seleccionar un producto.");
        }
        if (cmbMetodoPago.getValue() == null) {
            throw new ValidacionException("Debe seleccionar el método de pago.");
        }

        int cantidad = leerEntero(txtCantidad.getText(), 1, 100, "La cantidad debe estar entre 1 y 100.");
        int cantidadAgregados = leerEntero(txtCantidadAgregados.getText(), 0, 50, "La cantidad de agregados debe estar entre 0 y 50.");
        String agregado = cmbAgregado.getValue();
        if (agregado == null || agregado.equals("Ninguno")) {
            agregado = "";
        }
        if (cantidadAgregados > 0 && agregado.isEmpty()) {
            throw new ValidacionException("Debe elegir un agregado de la lista.");
        }
        if (cantidadAgregados == 0) {
            agregado = "";
        }
        LocalTime hora = leerHora(txtHora.getText());

        double precioProducto = preciosProductos[cmbProducto.getSelectionModel().getSelectedIndex()];
        double precioAgregado = precioDelAgregado(agregado);

        if (cmbTipo.getValue().equals("Domicilio")) {
            if (cmbZona.getValue() == null) {
                throw new ValidacionException("Debe seleccionar la zona.");
            }
            int distancia = leerEntero(txtDistancia.getText(), 1, 60, "La distancia debe estar entre 1 y 60 km.");
            return new PedidoDomicilio(id, dpFecha.getValue(), cliente,
                    cmbProducto.getValue(), cantidad, precioProducto, cmbMetodoPago.getValue(),
                    agregado, cantidadAgregados, precioAgregado,
                    cmbZona.getValue(), distancia, hora);
        } else {
            if (cmbAtendidoPor.getValue() == null) {
                throw new ValidacionException("Debe seleccionar quién atendió el pedido.");
            }
            int retiro = leerEntero(txtNumeroRetiro.getText(), 1, 99, "El número de retiro debe estar entre 1 y 99.");
            return new PedidoLocal(id, dpFecha.getValue(), cliente,
                    cmbProducto.getValue(), cantidad, precioProducto, cmbMetodoPago.getValue(),
                    agregado, cantidadAgregados, precioAgregado,
                    cmbAtendidoPor.getValue(), hora, retiro);
        }
    }

    // R2: cuenta todos los pedidos del cliente. R3: no cuenta los Pagado.
    private void verificarCupos(Pedido nuevo) throws CapacidadExcedidaException {
        int delCliente = 0;
        int domicilios = 0;
        int locales = 0;
        for (int i = 0; i < todos.size(); i++) {
            Pedido p = todos.get(i);
            if (p.getCliente().getId().equals(nuevo.getCliente().getId())) {
                delCliente++;
            }
            if (!estaPagado(p)) {
                if (p instanceof PedidoDomicilio) {
                    domicilios++;
                } else {
                    locales++;
                }
            }
        }
        if (delCliente >= 5) {
            throw new CapacidadExcedidaException("El cliente ya tiene 5 pedidos registrados.");
        }
        if (nuevo instanceof PedidoDomicilio && domicilios >= 20) {
            throw new CapacidadExcedidaException("Ya hay 20 pedidos a domicilio activos.");
        }
        if (nuevo instanceof PedidoLocal && locales >= 15) {
            throw new CapacidadExcedidaException("Ya hay 15 pedidos en local activos.");
        }
    }

    private Cliente buscarCliente(String nombre) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getNombre().equals(nombre)) {
                return clientes.get(i);
            }
        }
        return null;
    }

    private String tipoDe(Pedido p) {
        if (p instanceof PedidoDomicilio) {
            return "Domicilio";
        }
        return "Local";
    }

    private boolean estaPagado(Pedido p) {
        return p.getEstado() == Estado.PAGADO;
    }

    private String siguienteCodigo() {
        return "PED-" + String.format("%04d", contador);
    }

    private int leerEntero(String texto, int minimo, int maximo, String mensaje) throws ValidacionException {
        int valor;
        try {
            valor = Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new ValidacionException(mensaje);
        }
        if (valor < minimo || valor > maximo) {
            throw new ValidacionException(mensaje);
        }
        return valor;
    }

    private LocalTime leerHora(String texto) throws ValidacionException {
        try {
            return LocalTime.parse(texto.trim());
        } catch (Exception e) {
            throw new ValidacionException("La hora debe tener el formato HH:mm, por ejemplo 14:30.");
        }
    }

    private double precioDelAgregado(String agregado) {
        if (agregado.equals("Sachet gato")) {
            return 1200;
        }
        if (agregado.equals("Sachet perro")) {
            return 1500;
        }
        if (agregado.equals("Snack")) {
            return 2500;
        }
        if (agregado.equals("Juguete")) {
            return 5000;
        }
        return 0;
    }

    private void cargarLista() {
        lista.setAll(todos);
    }

    private void mostrarMensaje(String texto) {
        lblMensaje.setText(texto);
    }
}