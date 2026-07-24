package com.tiendaapp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ClienteConfig {

    @Value("${cliente.titulo:Título por Defecto}")
    private String titulo;

    @Value("${cliente.maximo:100}")
    private int maximo;

    public void mostrarInfo() {
        System.out.println("=== CONFIGURACIÓN DE CLIENTE ===");
        System.out.println("Título: " + titulo);
        System.out.println("Máximo: " + maximo);
        System.out.println("================================");
    }
}
