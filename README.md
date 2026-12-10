# Doggie Walker - Sistema de Gestión de Pedidos

Aplicación de escritorio en Java + JavaFX (MVC) con persistencia en MySQL (DAO / Repository).

## Integrantes
- **Benjamín Sandoval:** Base de datos (MySQL 3FN + MER), configuración Maven (`pom.xml`), `ConexionBD`, capa DAO (interfaces e implementaciones JDBC) y capa Repository (reglas R1, R2 y R3).
- **Gabriel Muñoz:** Modelo OOP (`Pedido`, `PedidoDomicilio`, `PedidoLocal`, `Cliente`, `Usuario`, `Estado`, `Pagable`, excepciones), vistas FXML, controladores y hoja de estilos CSS (I1).

## Cómo abrir en IntelliJ IDEA
1. Abrir IntelliJ IDEA -> **File -> Open** -> seleccionar el archivo `pom.xml` (elegir **Open as Project**).
2. Esperar a que Maven descargue las dependencias (`javafx-controls`, `javafx-fxml`, `mysql-connector-j`).
3. Ejecutar `sql/doggie_walker.sql` en MySQL.
4. Ajustar `USER` y `PASSWORD` en `src/main/java/cl/doggiewalker/util/ConexionBD.java` si tu MySQL local usa contraseña.
