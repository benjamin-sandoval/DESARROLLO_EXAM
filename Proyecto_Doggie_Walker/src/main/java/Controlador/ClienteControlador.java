package Controlador;

import Excepciones.ValidacionException;
import Modelo.Cliente;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ClienteControlador {

    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtDireccion;
    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cmbTipoVivienda;
    @FXML private Label lblMensaje;
    @FXML private TableView<Cliente> tablaClientes;
    @FXML private TableColumn<Cliente, String> colCodigo;
    @FXML private TableColumn<Cliente, String> colNombre;
    @FXML private TableColumn<Cliente, String> colTelefono;
    @FXML private TableColumn<Cliente, String> colDireccion;
    @FXML private TableColumn<Cliente, String> colVivienda;

    private ArrayList<Cliente> todos = new ArrayList<>();
    private ObservableList<Cliente> lista = FXCollections.observableArrayList();
    private int contador = 1;

    @FXML
    public void initialize() {
        cmbTipoVivienda.getItems().add("Casa");
        cmbTipoVivienda.getItems().add("Parcela");

        colCodigo.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colDireccion.setCellValueFactory(new PropertyValueFactory<>("direccion"));
        colVivienda.setCellValueFactory(new PropertyValueFactory<>("tipoVivienda"));
        tablaClientes.setItems(lista);

        limpiarFormulario();
    }

    @FXML
    private void guardarCliente() {
        try {
            if (cmbTipoVivienda.getValue() == null) {
                throw new ValidacionException("Debe seleccionar el tipo de vivienda.");
            }
            Cliente c = new Cliente(siguienteCodigo(),
                    txtNombre.getText().trim(),
                    txtTelefono.getText().trim(),
                    txtDireccion.getText().trim(),
                    cmbTipoVivienda.getValue());
            todos.add(c);
            contador++;
            cargarLista();
            limpiarFormulario();
            mostrarMensaje("Cliente " + c.getId() + " guardado correctamente.");
        } catch (ValidacionException e) {
            mostrarMensaje(e.getMessage());
        }
    }

    @FXML
    private void actualizarCliente() {
        Cliente seleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un cliente de la tabla para actualizar.");
            return;
        }
        try {
            if (cmbTipoVivienda.getValue() == null) {
                throw new ValidacionException("Debe seleccionar el tipo de vivienda.");
            }
            Cliente nuevo = new Cliente(seleccionado.getId(),
                    txtNombre.getText().trim(),
                    txtTelefono.getText().trim(),
                    txtDireccion.getText().trim(),
                    cmbTipoVivienda.getValue());
            int posicion = todos.indexOf(seleccionado);
            todos.set(posicion, nuevo);
            cargarLista();
            limpiarFormulario();
            mostrarMensaje("Cliente " + nuevo.getId() + " actualizado correctamente.");
        } catch (ValidacionException e) {
            mostrarMensaje(e.getMessage());
        }
    }

    @FXML
    private void limpiarFormulario() {
        txtNombre.clear();
        txtTelefono.clear();
        txtDireccion.clear();
        cmbTipoVivienda.setValue(null);
        tablaClientes.getSelectionModel().clearSelection();
        txtCodigo.setText(siguienteCodigo());
    }

    @FXML
    private void seleccionarCliente() {
        Cliente c = tablaClientes.getSelectionModel().getSelectedItem();
        if (c != null) {
            txtCodigo.setText(c.getId());
            txtNombre.setText(c.getNombre());
            txtTelefono.setText(c.getTelefono());
            txtDireccion.setText(c.getDireccion());
            cmbTipoVivienda.setValue(c.getTipoVivienda());
        }
    }

    @FXML
    private void buscar() {
        String texto = txtBuscar.getText().trim().toLowerCase();
        lista.clear();
        for (int i = 0; i < todos.size(); i++) {
            Cliente c = todos.get(i);
            if (c.getId().toLowerCase().contains(texto)
                    || c.getNombre().toLowerCase().contains(texto)
                    || c.getTelefono().contains(texto)) {
                lista.add(c);
            }
        }
    }

    private String siguienteCodigo() {
        if (contador < 10) {
            return "CLI-000" + contador;
        }
        if (contador < 100) {
            return "CLI-00" + contador;
        }
        if (contador < 1000) {
            return "CLI-0" + contador;
        }
        return "CLI-" + contador;
    }

    private void cargarLista() {
        lista.clear();
        for (int i = 0; i < todos.size(); i++) {
            lista.add(todos.get(i));
        }
    }

    private void mostrarMensaje(String texto) {
        lblMensaje.setText(texto);
    }
}