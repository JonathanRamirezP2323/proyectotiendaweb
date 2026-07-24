package com.tiendaapp.dto;

public class ResumenDTO {

    private long totalProductos;
    private long totalCategorias;
    private String valorInventario;

    public ResumenDTO() {
    }

    public long getTotalProductos() { return totalProductos; }
    public void setTotalProductos(long totalProductos) { this.totalProductos = totalProductos; }

    public long getTotalCategorias() { return totalCategorias; }
    public void setTotalCategorias(long totalCategorias) { this.totalCategorias = totalCategorias; }

    public String getValorInventario() { return valorInventario; }
    public void setValorInventario(String valorInventario) { this.valorInventario = valorInventario; }
}