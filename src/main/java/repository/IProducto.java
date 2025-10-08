package repository;

import entities.Producto;
import java.util.List;

public interface IProducto {
    Producto guardar(Producto producto);
    List<Producto> listar();
    Producto buscarPorId(Long id);
    boolean eliminar(Long id);
}





