package Business;

import Service.Producto;
import Service.ProductoDAO;
import java.math.BigDecimal;
import java.util.List;

public class ProductoBO {

    ProductoDAO dao = new ProductoDAO();

    public String registrarProducto(String codigo, String nombre, String descripcion,
                                    int categoriaId, String precio, String stock) {
        if (codigo.isEmpty() || nombre.isEmpty() || precio.isEmpty() || stock.isEmpty())
            return "Completa todos los campos obligatorios.";

        BigDecimal precioVal;
        int stockVal;
        try {
            precioVal = new BigDecimal(precio);
            stockVal  = Integer.parseInt(stock);
            if (precioVal.compareTo(BigDecimal.ZERO) < 0 || stockVal < 0)
                return "Precio y stock deben ser valores positivos.";
        } catch (NumberFormatException e) {
            return "Precio y stock deben ser números válidos.";
        }

        Producto p = new Producto();
        p.setCodigo(codigo.toUpperCase().trim());
        p.setNombre(nombre.trim());
        p.setDescripcion(descripcion.trim());
        p.setCategoriaId(categoriaId);
        p.setPrecio(precioVal);
        p.setStock(stockVal);

        return dao.registrar(p) ? "OK" : "Error al guardar en la base de datos.";
    }

    public List<Producto> listarTodos()                 { return dao.listar(0); }
    public List<Producto> listarPorCategoria(int catId) { return dao.listar(catId); }
    public List<Producto> obtenerAlertas()              { return dao.obtenerAlertasStockBajo(); }

    public String registrarVenta(int productoId, int cantidad) {
        if (cantidad <= 0) return "La cantidad debe ser mayor a cero.";
        return dao.actualizarStock(productoId, cantidad) ? "OK" : "Stock insuficiente.";
    }

    public String eliminarProducto(int productoId) {
        return dao.eliminar(productoId) ? "OK" : "No se pudo eliminar el producto.";
    }
}
