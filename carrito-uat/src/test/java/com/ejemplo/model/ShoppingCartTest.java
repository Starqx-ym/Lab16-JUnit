package com.ejemplo.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de Aceptación de Usuario (UAT) para el Carrito de Compras.
 * Estas pruebas verifican que el sistema cumple con las historias de usuario
 * y criterios de aceptación definidos.
 */
class ShoppingCartTest {

    private ShoppingCart cart;
    private Product productA;
    private Product productB;

    @BeforeEach
    void setUp() {
        // Preparar datos comunes para todas las pruebas
        cart = new ShoppingCart();
        productA = new Product("A", "Producto A", 10.0);
        productB = new Product("B", "Producto B", 15.0);
    }

    // ========== CA-01: Agregar primer producto al carrito vacío ==========
    @Test
    @DisplayName("CA-01: Agregar primer producto al carrito vacío")
    void CA01_debeAgregarPrimerProductoAlCarritoVacio() {
        // Dado que tengo un carrito vacío
        assertTrue(cart.isEmpty(), "El carrito debe iniciar vacío");

        // Cuando agrego 1 unidad del Producto A con precio $10.00
        cart.addProduct(productA, 1);

        // Entonces el carrito debe contener 1 item
        assertEquals(1, cart.getTotalItems(), "El carrito debe tener 1 item");
        
        // Y el total debe ser $10.00
        assertEquals(10.0, cart.getTotalAmount(), 0.001, "El total debe ser $10.00");
        
        // Y el carrito no debe estar vacío
        assertFalse(cart.isEmpty(), "El carrito no debe estar vacío");
        
        System.out.println("✅ CA-01 PASÓ: Producto agregado correctamente");
    }

    // ========== CA-02: Agregar más unidades del mismo producto ==========
    @Test
    @DisplayName("CA-02: Agregar más unidades del mismo producto")
    void CA02_debeAgregarMasUnidadesDelMismoProducto() {
        // Dado que el carrito ya contiene Producto A x1
        cart.addProduct(productA, 1);
        assertEquals(1, cart.getTotalItems(), "Pre-condición: debe tener 1 item");

        // Cuando agrego 2 unidades más del mismo producto
        cart.addProduct(productA, 2);

        // Entonces el carrito debe mostrar Producto A x3
        assertEquals(3, cart.getTotalItems(), "El carrito debe tener 3 items en total");
        
        // Y el total a pagar debe ser $30.00
        assertEquals(30.0, cart.getTotalAmount(), 0.001, "El total debe ser $30.00");
        
        System.out.println("✅ CA-02 PASÓ: Cantidad incrementada correctamente");
    }

    // ========== CA-03: Actualizar cantidad de producto existente ==========
    @Test
    @DisplayName("CA-03: Actualizar cantidad de producto existente")
    void CA03_debeActualizarCantidadDeProductoExistente() {
        // Dado que el carrito contiene Producto A x1 (precio $10.00)
        cart.addProduct(productA, 1);

        // Cuando actualizo la cantidad a 3
        cart.updateQuantity("A", 3);

        // Entonces el carrito debe mostrar Producto A x3
        assertEquals(3, cart.getTotalItems(), "El carrito debe tener 3 items");
        
        // Y el total a pagar debe ser $30.00
        assertEquals(30.0, cart.getTotalAmount(), 0.001, "El total debe ser $30.00");
        
        System.out.println("✅ CA-03 PASÓ: Cantidad actualizada correctamente");
    }

    // ========== CA-04: Actualizar cantidad de producto inexistente ==========
    @Test
    @DisplayName("CA-04: Actualizar cantidad de producto inexistente")
    void CA04_debeLanzarErrorAlActualizarProductoInexistente() {
        // Dado que el carrito está vacío o no contiene el Producto X
        assertTrue(cart.isEmpty(), "El carrito debe estar vacío");

        // Cuando intento actualizar cantidad de un producto que no existe
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            cart.updateQuantity("X", 5);
        });

        // Entonces se lanza excepción con mensaje apropiado
        assertTrue(exception.getMessage().contains("no está en el carrito"),
                "El mensaje debe indicar que el producto no está en el carrito");
        
        System.out.println("✅ CA-04 PASÓ: Validación de producto inexistente correcta");
    }

    // ========== CA-05: Eliminar producto existente del carrito ==========
    @Test
    @DisplayName("CA-05: Eliminar producto existente del carrito")
    void CA05_debeEliminarProductoExistenteDelCarrito() {
        // Dado que el carrito contiene Producto A x1
        cart.addProduct(productA, 1);
        assertFalse(cart.isEmpty(), "Pre-condición: el carrito debe tener items");

        // Cuando elimino el Producto A
        cart.removeProduct("A");

        // Entonces el carrito debe quedar vacío
        assertTrue(cart.isEmpty(), "El carrito debe estar vacío");
        
        // Y el total de items debe ser 0
        assertEquals(0, cart.getTotalItems(), "El total de items debe ser 0");
        
        // Y el total a pagar debe ser $0.00
        assertEquals(0.0, cart.getTotalAmount(), 0.001, "El total debe ser $0.00");
        
        System.out.println("✅ CA-05 PASÓ: Producto eliminado correctamente");
    }

    // ========== CA-06: Eliminar producto inexistente ==========
    @Test
    @DisplayName("CA-06: Eliminar producto inexistente")
    void CA06_debeLanzarErrorAlEliminarProductoInexistente() {
        // Dado que el carrito está vacío
        assertTrue(cart.isEmpty(), "El carrito debe estar vacío");

        // Cuando intento eliminar un producto que no existe
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            cart.removeProduct("X");
        });

        // Entonces se lanza excepción con mensaje apropiado
        assertTrue(exception.getMessage().contains("no está en el carrito"),
                "El mensaje debe indicar que el producto no está en el carrito");
        
        System.out.println("✅ CA-06 PASÓ: Validación de eliminación correcta");
    }

    // ========== CA-07: Ver resumen con múltiples productos ==========
    @Test
    @DisplayName("CA-07: Ver resumen con múltiples productos")
    void CA07_debeCalcularCorrectamenteTotalesConMultiplesProductos() {
        // Dado que agregué Producto A x2 ($10.00 c/u) y Producto B x1 ($15.00)
        cart.addProduct(productA, 2);
        cart.addProduct(productB, 1);

        // Cuando consulto el resumen del carrito
        // Entonces debo ver:
        
        // Total de items: 3
        assertEquals(3, cart.getTotalItems(), "El total de items debe ser 3");
        
        // Total a pagar: $35.00
        assertEquals(35.0, cart.getTotalAmount(), 0.001, "El total debe ser $35.00");
        
        // Lista de productos correcta
        assertEquals(2, cart.getItems().size(), "Debe haber 2 tipos de productos diferentes");
        
        System.out.println("✅ CA-07 PASÓ: Resumen con múltiples productos correcto");
    }

    // ========== CA-08: Vaciar carrito con productos ==========
    @Test
    @DisplayName("CA-08: Vaciar carrito con productos")
    void CA08_debeVaciarCarritoCompletamente() {
        // Dado que el carrito contiene varios productos
        cart.addProduct(productA, 2);
        cart.addProduct(productB, 1);
        assertFalse(cart.isEmpty(), "Pre-condición: el carrito debe tener items");

        // Cuando vacío el carrito
        cart.clear();

        // Entonces el carrito debe quedar completamente vacío
        assertTrue(cart.isEmpty(), "El carrito debe estar vacío");
        
        // Y el total de items debe ser 0
        assertEquals(0, cart.getTotalItems(), "El total de items debe ser 0");
        
        // Y el total a pagar debe ser $0.00
        assertEquals(0.0, cart.getTotalAmount(), 0.001, "El total debe ser $0.00");
        
        System.out.println("✅ CA-08 PASÓ: Carrito vaciado correctamente");
    }

    // ========== CA-09: Agregar producto con cantidad negativa ==========
    @Test
    @DisplayName("CA-09: Agregar producto con cantidad negativa")
    void CA09_debeLanzarErrorAlAgregarCantidadNegativa() {
        // Dado que intento agregar un producto
        // Cuando especifico una cantidad negativa
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            cart.addProduct(productA, -1);
        });

        // Entonces el sistema debe rechazar la operación
        assertTrue(exception.getMessage().contains("debe ser mayor que cero"),
                "El mensaje debe indicar que la cantidad debe ser mayor que cero");
        
        System.out.println("✅ CA-09 PASÓ: Validación de cantidad negativa correcta");
    }

    // ========== CA-10: Agregar producto con cantidad cero ==========
    @Test
    @DisplayName("CA-10: Agregar producto con cantidad cero")
    void CA10_debeLanzarErrorAlAgregarCantidadCero() {
        // Dado que intento agregar un producto
        // Cuando especifico una cantidad de cero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            cart.addProduct(productA, 0);
        });

        // Entonces el sistema debe rechazar la operación
        assertTrue(exception.getMessage().contains("debe ser mayor que cero"),
                "El mensaje debe indicar que la cantidad debe ser mayor que cero");
        
        System.out.println("✅ CA-10 PASÓ: Validación de cantidad cero correcta");
    }

    // ========== PRUEBAS ADICIONALES ==========

    @Test
    @DisplayName("EXTRA: Validar precio negativo en producto")
    void debeRechazarProductoConPrecioNegativo() {
        // Cuando intento crear un producto con precio negativo
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Product("Z", "Producto Invalido", -5.0);
        });

        // Entonces se rechaza la operación
        assertTrue(exception.getMessage().contains("precio no puede ser negativo"),
                "El mensaje debe indicar que el precio no puede ser negativo");
        
        System.out.println("✅ EXTRA PASÓ: Validación de precio negativo correcta");
    }

    @Test
    @DisplayName("EXTRA: Verificar que getItems() retorna colección correcta")
    void debeRetornarColeccionDeItemsCorrecta() {
        // Dado un carrito con productos
        cart.addProduct(productA, 2);
        cart.addProduct(productB, 3);

        // Cuando obtengo los items
        var items = cart.getItems();

        // Entonces debe haber 2 items diferentes
        assertEquals(2, items.size(), "Debe haber 2 tipos de productos");
        
        // Y las cantidades deben ser correctas
        boolean foundA = false;
        boolean foundB = false;
        
        for (CartItem item : items) {
            if (item.getProduct().getId().equals("A")) {
                assertEquals(2, item.getQuantity(), "Producto A debe tener cantidad 2");
                foundA = true;
            }
            if (item.getProduct().getId().equals("B")) {
                assertEquals(3, item.getQuantity(), "Producto B debe tener cantidad 3");
                foundB = true;
            }
        }
        
        assertTrue(foundA && foundB, "Deben encontrarse ambos productos");
        System.out.println("✅ EXTRA PASÓ: Colección de items correcta");
    }
}