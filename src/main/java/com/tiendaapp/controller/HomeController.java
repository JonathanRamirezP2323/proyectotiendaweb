package com.tiendaapp.controller;

import com.tiendaapp.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ProductoService servicio;

    public HomeController(ProductoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("resumen", servicio.obtenerResumen());
        return "inicio";
    }
}