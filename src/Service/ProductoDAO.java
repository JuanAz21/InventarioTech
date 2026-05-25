package Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    private Producto mapear(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setId(rs.getInt("id"));
        p.setCodigo(rs.getString("codigo"));
        p.setNombre(rs.getString("nombre"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setCategoriaId(rs.getInt("categoria_id"));
        p.setCategoriaNombre(rs.getString("categoria_nombre"));
        p.setPrecio(rs.getBigDecimal("precio"));
        p.setStock(rs.getInt("stock"));
        p.setActivo(rs.getBoolean("activo"));
        return p;
    }

    public boolean registrar(Producto p) {
        String sql = "INSERT INTO productos (codigo, nombre, descripcion, categoria_id, precio, stock) "
                   + "VALUES (?,?,?,?,?,?)";
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getCodigo());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getDescripcion());
            ps.setInt(4, p.getCategoriaId());
            ps.setBigDecimal(5, p.getPrecio());
            ps.setInt(6, p.getStock());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error registrar: " + e.getMessage());
            return false;
        }
    }

    public List<Producto> listar(int categoriaId) {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT p.*, c.nombre AS categoria_nombre "
                   + "FROM productos p JOIN categorias c ON c.id = p.categoria_id "
                   + "WHERE p.activo = TRUE "
                   + "AND (? = 0 OR p.categoria_id = ?) "
                   + "ORDER BY c.nombre, p.nombre";
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, categoriaId);
            ps.setInt(2, categoriaId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            System.out.println("Error listar: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizarStock(int productoId, int cantidad) {
        String sql = "UPDATE productos SET stock = stock - ? WHERE id = ? AND stock >= ?";
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, cantidad);
            ps.setInt(2, productoId);
            ps.setInt(3, cantidad);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error stock: " + e.getMessage());
            return false;
        }
    }

    public List<Producto> obtenerAlertasStockBajo() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT p.*, c.nombre AS categoria_nombre "
                   + "FROM productos p JOIN categorias c ON c.id = p.categoria_id "
                   + "WHERE p.activo = TRUE AND p.stock < 2 ORDER BY p.stock";
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            System.out.println("Error alertas: " + e.getMessage());
        }
        return lista;
    }

    public boolean eliminar(int productoId) {
        String sql = "UPDATE productos SET activo = FALSE WHERE id = ?";
        try (Connection con = conexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, productoId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error eliminar: " + e.getMessage());
            return false;
        }
    }
    
    public boolean actualizar(int id, String nombre, int categoriaId, java.math.BigDecimal precio, int stock) {
    String sql = "UPDATE productos SET nombre=?, categoria_id=?, precio=?, stock=? WHERE id=?";
    try (Connection con = conexionBD.obtenerConexion();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, nombre);
        ps.setInt(2, categoriaId);
        ps.setBigDecimal(3, precio);
        ps.setInt(4, stock);
        ps.setInt(5, id);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.out.println("Error actualizar: " + e.getMessage());
        return false;
    }
}
    
    public boolean eliminarPorCodigo(String codigo) {
    String sql = "UPDATE productos SET activo = FALSE WHERE codigo = ? AND activo = TRUE";
    try (Connection con = conexionBD.obtenerConexion();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, codigo);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.out.println("Error eliminar: " + e.getMessage());
        return false;
    }
}
    
    public Service.Producto buscarPorCodigo(String codigo) {
    String sql = "SELECT p.*, c.nombre AS categoria_nombre "
               + "FROM productos p JOIN categorias c ON c.id = p.categoria_id "
               + "WHERE p.codigo = ? AND p.activo = TRUE";
    try (Connection con = conexionBD.obtenerConexion();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, codigo);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) return mapear(rs);
    } catch (SQLException e) {
        System.out.println("Error buscar: " + e.getMessage());
    }
    return null;
}
    
    
}
