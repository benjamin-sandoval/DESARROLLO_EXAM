package Modelo;

import Excepciones.ValidacionException;

public class Cliente {

    private String id;
    private String nombre;
    private String telefono;
    private String direccion;
    private String tipoVivienda;

    public Cliente(String id, String nombre, String telefono, String direccion, String tipoVivienda) throws ValidacionException {
        this.id = id;
        setNombre(nombre);
        setTelefono(telefono);
        setDireccion(direccion);
        setTipoVivienda(tipoVivienda);
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getDireccion() { return direccion; }
    public String getTipoVivienda() { return tipoVivienda; }

    public void setNombre(String nombre) throws ValidacionException {
        if (nombre.isEmpty() || nombre.length() > 50) {
            throw new ValidacionException("El nombre debe tener entre 1 y 50 caracteres.");
        }
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) throws ValidacionException {
        if (telefono.length() != 9) {
            throw new ValidacionException("El teléfono debe tener 9 dígitos numéricos.");
        }
        for (int i = 0; i < telefono.length(); i++) {
            if (!Character.isDigit(telefono.charAt(i))) {
                throw new ValidacionException("El teléfono debe tener 9 dígitos numéricos.");
            }
        }
        this.telefono = telefono;
    }

    public void setDireccion(String direccion) throws ValidacionException {
        if (direccion.isEmpty()) {
            throw new ValidacionException("La dirección es obligatoria.");
        }
        this.direccion = direccion;
    }

    public void setTipoVivienda(String tipoVivienda) throws ValidacionException {
        if (!tipoVivienda.equals("Casa") && !tipoVivienda.equals("Parcela")) {
            throw new ValidacionException("El tipo de vivienda debe ser Casa o Parcela.");
        }
        this.tipoVivienda = tipoVivienda;
    }
}
