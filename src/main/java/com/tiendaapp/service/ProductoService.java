package com.tiendaapp.service;

import com.tiendaapp.dto.ProductoDTO;
import com.tiendaapp.dto.ResumenDTO;
import com.tiendaapp.modelo.Producto;
import com.tiendaapp.repository.CategoriaRepository;
import com.tiendaapp.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repo;
    private final CategoriaRepository catRepo;

    public ProductoService(ProductoRepository repo, CategoriaRepository catRepo) {
        this.repo = repo;
        this.catRepo = catRepo;
    }

    public List<ProductoDTO> listarDTO() {
        return repo.findAll().stream()
                .map(this::aDTO)
                .toList();
    }

    public List<ProductoDTO> buscarPorNombreDTO(String texto) {
        return repo.findByNombreContainingIgnoreCase(texto).stream()
                .map(this::aDTO)
                .toList();
    }

    public Producto buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void guardar(Producto p, Long categoriaId) {
        if (categoriaId != null) {
            p.setCategoria(catRepo.findById(categoriaId).orElse(null));
        } else {
            p.setCategoria(null);
        }
        repo.save(p);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }

    public ResumenDTO obtenerResumen() {
        ResumenDTO r = new ResumenDTO();
        r.setTotalProductos(repo.count());
        r.setTotalCategorias(catRepo.count());
        double total = repo.findAll().stream()
                .mapToDouble(p -> p.getPrecio() * p.getStock())
                .sum();
        r.setValorInventario(String.format("$ %.2f", total));
        return r;
    }

    private ProductoDTO aDTO(Producto p) {
        ProductoDTO d = new ProductoDTO();
        d.setId(p.getId());
        d.setNombre(p.getNombre());
        d.setPrecio(p.getPrecio());
        d.setStock(p.getStock());
        d.setCategoriaNombre(
                p.getCategoria() == null ? "Sin categoria"
                        : p.getCategoria().getNombre());
        d.setPrecioFormateado(String.format("$ %.2f", p.getPrecio()));
        return d;
    }
}