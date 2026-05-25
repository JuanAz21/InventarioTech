package Business;

import Service.Categoria;
import Service.CategoriaDAO;
import java.util.List;

public class CategoriaBO {

    CategoriaDAO dao = new CategoriaDAO();

    public List<Categoria> listarCategorias() {
        return dao.listarTodas();
    }
}
