package org.ejemplo.model;

public class Producto {
    private String id; // RavenDB asignará el ID autogenerado acá
    private String nombre;
    private String marca;
    private double precio;
    private int stock;

    // Constructores, Getters y Setters
    public Producto() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}