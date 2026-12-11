package cl.doggiewalker.dao;

import cl.doggiewalker.model.Cliente;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ClienteDAO {
    boolean insertar(Cliente cliente) throws SQLException;
    boolean actualizar(Cliente cliente) throws SQLException;
    Optional<Cliente> buscarPorId(String id) throws SQLException;
    List<Cliente> listarTodos() throws SQLException;
    String obtenerSiguienteId() throws SQLException;
}
