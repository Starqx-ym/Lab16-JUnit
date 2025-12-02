package com.ejemplo.model;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Representa el carrito de compras de un usuario.
 * Permite agregar, eliminar y actualizar productos.
 */
public class ShoppingCart {
    // Usamos LinkedHashMap para mantener el orden de inserción
    private final Map<String, CartItem> items = new LinkedHashMap<>();

    /**
     * Agrega un producto al carrito con la cantidad especificada.
     * Si el producto ya existe, incrementa su cantidad.
     * 
     * @param product Producto a agregar
     * @param quantity Cantidad a agregar (debe ser mayor que cero)
     * @throws IllegalArgumentException si la cantidad es menor o igual a cero
     */
    public void addProduct(Product product, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        
        CartItem existing = items.get(product.getId());
        if (existing != null) {
            // Si ya existe, sumamos a la cantidad actual
            existing.setQuantity(existing.getQuantity() + quantity);
        } else {
            // Si no existe, creamos un nuevo item
            items.put(product.getId(), new CartItem(product, quantity));
        }
    }

    /**
     * Elimina un producto del carrito.
     * 
     * @param productId ID del producto a eliminar
     * @throws IllegalArgumentException si el producto no está en el carrito
     */
    public void removeProduct(String productId) {
        if (!items.containsKey(productId)) {
            throw new IllegalArgumentException("El producto no está en el carrito");
        }
        items.remove(productId);
    }

    /**
     * Actualiza la cantidad de un producto existente en el carrito.
     * 
     * @param productId ID del producto a actualizar
     * @param newQuantity Nueva cantidad (debe ser mayor que cero)
     * @throws IllegalArgumentException si la cantidad es menor o igual a cero
     *         o si el producto no está en el carrito
     */
    public void updateQuantity(String productId, int newQuantity) {
        if (newQuantity <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        
        CartItem existing = items.get(productId);
        if (existing == null) {
            throw new IllegalArgumentException("El producto no está en el carrito");
        }
        
        existing.setQuantity(newQuantity);
    }

    /**
     * Vacía completamente el carrito.
     */
    public void clear() {
        items.clear();
    }

    /**
     * Obtiene todos los items del carrito.
     * 
     * @return Colección de items en el carrito
     */
    public Collection<CartItem> getItems() {
        return items.values();
    }

    /**
     * Calcula el número total de items (sumando cantidades).
     * 
     * @return Total de items en el carrito
     */
    public int getTotalItems() {
        return items.values().stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }

    /**
     * Calcula el monto total a pagar (suma de todos los subtotales).
     * 
     * @return Monto total del carrito
     */
    public double getTotalAmount() {
        return items.values().stream()
                .mapToDouble(CartItem::getSubtotal)
                .sum();
    }

    /**
     * Verifica si el carrito está vacío.
     * 
     * @return true si no hay items, false en caso contrario
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    @Override
    public String toString() {
        return String.format("ShoppingCart[items=%d, total=%.2f]", 
                           getTotalItems(), getTotalAmount());
    }
}