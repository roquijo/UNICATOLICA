package com.devsenior.producto_api.model;


public class ProductoDto {



    private Double precio;
    private String nombre;
    private Integer cantidad;
    private Boolean stock;

    // Constructores
    public ProductoDto() {
    }

    public ProductoDto(Long id, Double precio, String nombre, Integer cantidad, Boolean stock) {
        this.precio = precio;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.stock = stock;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Boolean getStock() {
        return stock;
    }

    public void setStock(Boolean stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Producto{" +
                ", precio=" + precio +
                ", nombre='" + nombre + '\'' +
                ", cantidad=" + cantidad +
                ", stock=" + stock +
                '}';
    }
}