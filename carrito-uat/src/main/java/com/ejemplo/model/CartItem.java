package com.ejemplo.model;

/**
 * Representa un item dentro del carrito de compras.
 * Contiene un producto y la cantidad seleccionada.
 */
public class CartItem {
    private final Product product;
    private int quantity;

    /**
     * Constructor para crear un item del carrito.
     * 
     * @param product Producto a agregar
     * @param quantity Cantidad del producto (debe ser mayor que cero)
     * @throws IllegalArgumentException si la cantidad es menor o igual a cero
     */
    public CartItem(Product product, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    /**
     * Actualiza la cantidad del producto.
     * 
     * @param quantity Nueva cantidad (debe ser mayor que cero)
     * @throws IllegalArgumentException si la cantidad es menor o igual a cero
     */
    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        this.quantity = quantity;
    }

    /**
     * Calcula el subtotal de este item (precio * cantidad).
     * 
     * @return Subtotal del item
     */
    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return String.format("CartItem[product=%s, quantity=%d, subtotal=%.2f]", 
                           product.getName(), quantity, getSubtotal());
    }
}