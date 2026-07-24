package com.tiendaapp.controller;

import com.tiendaapp.modelo.Cliente;
import com.tiendaapp.service.ClienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ClienteController {

    private final ClienteService service;

    // Inyección de dependencias por constructor
    public ClienteController(ClienteService service) {
        this.service = service;
    }

    // 1. Muestra la tabla de clientes
    @GetMapping("/clientes")
    public String listar(Model model) {
        model.addAttribute("clientes", service.listarTodos());
        return "clientes/lista";
    }

    // 2. Muestra el formulario vacío
    @GetMapping("/clientes/nuevo")
    public String formulario(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "clientes/formulario";
    }

    // 3. Recibe datos del form, guarda y redirige a /clientes
    @PostMapping("/clientes/guardar")
    public String guardar(@ModelAttribute Cliente cliente) {
        service.agregar(cliente);
        return "redirect:/clientes";
    }

    // 4. Recibe @RequestParam String nombre, filtra y muestra resultados
    @GetMapping("/clientes/buscar")
    public String buscar(@RequestParam(name = "nombre", required = false) String nombre, Model model) {
        model.addAttribute("clientes", service.buscarPorNombre(nombre));
        return "clientes/lista";
    }
}
