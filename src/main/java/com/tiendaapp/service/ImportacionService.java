package com.tiendaapp.service;

import com.tiendaapp.dto.ApiProducto;
import com.tiendaapp.modelo.Categoria;
import com.tiendaapp.modelo.Producto;
import com.tiendaapp.repository.CategoriaRepository;
import com.tiendaapp.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ImportacionService {

    private static final String API_URL =
            "https://dummyjson.com/products?limit=20";

    private final ProductoRepository prodRepo;
    private final CategoriaRepository catRepo;
    private final RestClient restClient;

    public ImportacionService(ProductoRepository prodRepo, CategoriaRepository catRepo) {
        this.prodRepo = prodRepo;
        this.catRepo = catRepo;
        this.restClient = RestClient.create();
    }

    public int importar() {
        ApiProducto.Respuesta respuesta = restClient.get()
                .uri(API_URL)
                .retrieve()
                .body(ApiProducto.Respuesta.class);

        if (respuesta == null || respuesta.products() == null) {
            return 0;
        }

        int contador = 0;
        for (ApiProducto.Item item : respuesta.products()) {

            Producto p = new Producto();
            p.setNombre(item.title());
            p.setPrecio(item.price());
            p.setStock(item.stock());
            p.setImagenUrl(item.imagen());
            p.setCategoria(buscarOCrearCategoria(item.category()));

            prodRepo.save(p);
            contador++;
        }
        return contador;
    }

    private Categoria buscarOCrearCategoria(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return null;
        }
        return catRepo.findByNombre(nombre)
                .orElseGet(() -> {
                    Categoria c = new Categoria();
                    c.setNombre(nombre);
                    return catRepo.save(c);
                });
    }
}
