package com.tiendaapp.controller;

import com.tiendaapp.modelo.Producto;
import com.tiendaapp.service.CategoriaService;
import com.tiendaapp.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService service;
    private final CategoriaService catService;

    public ProductoController(ProductoService service, CategoriaService catService) {
        this.service = service;
        this.catService = catService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("productos", service.listarDTO());
        return "productos/lista";
    }

    @GetMapping("/nuevo")
    public String formulario(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", catService.listarTodas());
        return "productos/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("producto", service.buscarPorId(id));
        model.addAttribute("categorias", catService.listarTodas());
        return "productos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Producto producto,
                          @RequestParam(required = false) Long categoriaId,
                          BindingResult result,
                          RedirectAttributes flash,
                          Model model) {

        if (result.hasErrors()) {
            return "productos/formulario";
        }

        service.guardar(producto, categoriaId);
        flash.addFlashAttribute("exito", "Producto guardado correctamente");
        return "redirect:/productos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, Model model) {
        service.eliminar(id);
        model.addAttribute("exito", "Producto eliminado");
        return "redirect:/productos";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam String q, Model model) {
        model.addAttribute("productos", service.buscarPorNombreDTO(q));
        return "productos/lista";
    }
}