package u3.main.service;

import java.util.List;

import org.springframework.stereotype.Service;

import u3.main.model.Producto;

@Service
public class ProductoService {

    private List<Producto> productos = List.of(
        new Producto(1,"Joyeria",15000),
        new Producto(2,"Hamburguesa",300),
        new Producto(3,"PC Gamer RTX 5090",800)
    );

    public List<Producto> obtenerTodos(){
        return productos;
    }

    public Producto obtenerPorId(int id){
        return productos.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }
}