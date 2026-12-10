package cl.doggiewalker.dao;

import cl.doggiewalker.model.Usuario;
import java.sql.SQLException;
import java.util.Optional;

public interface UsuarioDAO {
    Optional<Usuario> autenticar(String nombreUsuario, String contrasena) throws SQLException;
}
