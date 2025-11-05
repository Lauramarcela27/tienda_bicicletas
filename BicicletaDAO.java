import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BicicletaDAO {
    // ...

    public void registrarBicicleta(Bicicletas bici) {
        String SQL = "INSERT INTO Bicicletas (marca, modelo, tipo, talla, precio_venta, stock) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL)) {
            
            stmt.setString(1, bici.getMarca());
            stmt.setString(2, bici.getModelo());
            stmt.setString(3, bici.getTipo());
            stmt.setString(4, bici.getTalla());
            stmt.setDouble(5, bici.getPrecioVenta());
            stmt.setInt(6, bici.getStock());
            
            int filasAfectadas = stmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Bicicleta registrada con éxito.");
            }
        } catch (SQLException e) {
            System.err.println("Error al registrar bicicleta: " + e.getMessage());
        }
    }
    
    // ... Otros métodos
}
