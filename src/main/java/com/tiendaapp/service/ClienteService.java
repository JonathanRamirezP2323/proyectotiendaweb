package com.tiendaapp.service;

import com.tiendaapp.modelo.Cliente;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    private final List<Cliente> clientes = new ArrayList<>();
    private Long nextId = 1L;

    public ClienteService() {
        agregar(new Cliente(null, "Juan Pérez", "juan.perez@gmail.com", "0991234567"));
        agregar(new Cliente(null, "Maria López", "maria.lopez@gmail.com", "0987654321"));
    }

    public List<Cliente> listarTodos() {
        return clientes;
    }

    public void agregar(Cliente c) {
        c.setId(nextId++);
        clientes.add(c);
    }

    public List<Cliente> buscarPorNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return clientes;
        }
        return clientes.stream()
                .filter(c -> c.getNombre() != null &&
                        c.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .collect(Collectors.toList());
    }
}