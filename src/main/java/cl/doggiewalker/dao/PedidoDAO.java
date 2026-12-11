package cl.doggiewalker.dao;

import cl.doggiewalker.model.Pedido;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface PedidoDAO {
    boolean insertar(Pedido pedido) throws SQLException;
    boolean actualizar(Pedido pedido) throws SQLException;
    boolean eliminar(String id) throws SQLException;
    Optional<Pedido> buscarPorId(String id) throws SQLException;
    List<Pedido> listarTodos() throws SQLException;
    String obtenerSiguienteCodigo() throws SQLException;
    int contarPedidosPorCliente(String clienteId) throws SQLException;
    int contarPedidosActivosPorTipo(String tipoPedido) throws SQLException;
}
