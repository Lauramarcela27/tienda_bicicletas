import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BicicletaDAO {
    // ... otros métodos

    public List<Bicicleta> obtenerInventario() {
        List<Bicicleta> inventario = new ArrayList<>();
        String SQL = "SELECT id, marca, modelo, tipo, talla, precio_venta, stock FROM Bicicletas ORDER BY stock DESC";
        
        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Bicicleta bici = new Bicicleta();
                bici.setId(rs.getInt("id"));
                bici.setMarca(rs.getString("marca"));
                bici.setModelo(rs.getString("modelo"));
                bici.setTipo(rs.getString("tipo"));
                bici.setTalla(rs.getString("talla"));
                bici.setPrecioVenta(rs.getDouble("precio_venta"));
                bici.setStock(rs.getInt("stock"));
                inventario.add(bici);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener inventario: " + e.getMessage());
        }
        return inventario;
    }
}