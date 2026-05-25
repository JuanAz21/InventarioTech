package Service;

import java.math.BigDecimal;

public class Producto {
    private int        id;
    private String     codigo;
    private String     nombre;
    private String     descripcion;
    private int        categoriaId;
    private String     categoriaNombre;
    private BigDecimal precio;
    private int        stock;
    private boolean    activo;

    public Producto() { this.activo = true; }

    public int        getId()              { return id; }
    public String     getCodigo()          { return codigo; }
    public String     getNombre()          { return nombre; }
    public String     getDescripcion()     { return descripcion; }
    public int        getCategoriaId()     { return categoriaId; }
    public String     getCategoriaNombre() { return categoriaNombre; }
    public BigDecimal getPrecio()          { return precio; }
    public int        getStock()           { return stock; }
    public boolean    isActivo()           { return activo; }

    public void setId(int id)                     { this.id = id; }
    public void setCodigo(String codigo)          { this.codigo = codigo; }
    public void setNombre(String nombre)          { this.nombre = nombre; }
    public void setDescripcion(String d)          { this.descripcion = d; }
    public void setCategoriaId(int categoriaId)   { this.categoriaId = categoriaId; }
    public void setCategoriaNombre(String nombre) { this.categoriaNombre = nombre; }
    public void setPrecio(BigDecimal precio)      { this.precio = precio; }
    public void setStock(int stock)               { this.stock = stock; }
    public void setActivo(boolean activo)         { this.activo = activo; }

    public boolean tieneStockBajo() { return stock < 2; }
}