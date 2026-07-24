package com.tiendaapp.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

public class ApiProducto {

    // Envoltorio: la API devuelve { "products": [ ... ], "total": 30, ... }
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Respuesta(List<Item> products) { }

    // Cada producto del arreglo
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Item(
            String title,
            Double price,
            Integer stock,
            String imagen,
            String category
    ) { }
}