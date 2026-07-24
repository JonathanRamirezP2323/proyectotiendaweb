package com.tiendaapp.controller;

import com.tiendaapp.service.ImportacionService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ImportacionController {

    private final ImportacionService servicio;

    public ImportacionController(ImportacionService servicio) {
        this.servicio = servicio;
    }

    @PostMapping("/productos/importar")
    public String importar(RedirectAttributes flash) {
        try {
            int cantidad = servicio.importar();
            flash.addFlashAttribute("exito",
                    "Se importaron " + cantidad + " productos desde la API");
        } catch (Exception e) {
            e.printStackTrace();
            flash.addFlashAttribute("error",
                    "No se pudo conectar con la API. Revise su conexion a internet.");
        }
        return "redirect:/productos";
    }
}