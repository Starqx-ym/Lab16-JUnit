package com.ejemplo.model;

/**
 * Representa un producto en la tienda online.
 * Cada producto tiene un ID único, nombre y precio.
 */
public class Product {
    private final String id;
    private final String name;
    private final double price;

    /**
     * Constructor para crear un producto.
     * 
     * @param id Identificador único del producto
     * @param name Nombre del producto
     * @param price Precio del producto (debe ser no negativo)
     * @throws IllegalArgumentException si el precio es negativo
     */
    public Product(String id, String name, double price) {
        if (price < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("Product[id=%s, name=%s, price=%.2f]", id, name, price);
    }
}