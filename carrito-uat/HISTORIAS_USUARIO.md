Historias de Usuario - Carrito de Compras

HU-01: Agregar producto al carrito

Como usuario de la tienda online

Quiero agregar un producto al carrito

Para poder comprarlo más adelante

Criterios de Aceptación

CA-01.1: Agregar producto nuevo



Dado que tengo un carrito vacío

Cuando agrego 1 unidad del "Producto A" con precio $10.00

Entonces el carrito debe contener 1 item

Y el total debe ser $10.00

Y el carrito no debe estar vacío



CA-01.2: Agregar más unidades del mismo producto



Dado que el carrito ya contiene "Producto A" x1

Cuando agrego 2 unidades más del mismo producto

Entonces el carrito debe mostrar "Producto A" x3

Y el total de items debe ser 3

Y el total a pagar debe ser $30.00



CA-01.3: Validación de cantidad



Dado que intento agregar un producto

Cuando especifico una cantidad de 0 o negativa

Entonces el sistema debe rechazar la operación

Y mostrar un mensaje de error





HU-02: Actualizar cantidad de un producto

Como usuario de la tienda online

Quiero cambiar la cantidad de un producto en el carrito

Para ajustar mi compra sin tener que eliminarlo y agregarlo nuevamente

Criterios de Aceptación

CA-02.1: Aumentar cantidad



Dado que el carrito contiene "Producto A" x1 (precio $10.00)

Cuando actualizo la cantidad a 3

Entonces el carrito debe mostrar "Producto A" x3

Y el total de items debe ser 3

Y el total a pagar debe ser $30.00



CA-02.2: Validación de producto existente



Dado que intento actualizar la cantidad de un producto

Cuando el producto no está en el carrito

Entonces el sistema debe rechazar la operación

Y mostrar un mensaje "El producto no está en el carrito"





HU-03: Eliminar producto del carrito

Como usuario de la tienda online

Quiero eliminar un producto del carrito

Para remover artículos que ya no deseo comprar

Criterios de Aceptación

CA-03.1: Eliminar producto existente



Dado que el carrito contiene "Producto A" x1

Cuando elimino el "Producto A"

Entonces el carrito debe quedar vacío

Y el total de items debe ser 0

Y el total a pagar debe ser $0.00



CA-03.2: Validación de producto inexistente



Dado que tengo un carrito vacío

Cuando intento eliminar un producto que no existe

Entonces el sistema debe rechazar la operación

Y mostrar un mensaje "El producto no está en el carrito"





HU-04: Ver resumen del carrito

Como usuario de la tienda online

Quiero ver el resumen de mi carrito

Para conocer qué productos tengo y cuánto voy a pagar

Criterios de Aceptación

CA-04.1: Carrito con múltiples productos



Dado que agregué "Producto A" x2 ($10.00 c/u) y "Producto B" x1 ($15.00)

Cuando consulto el resumen del carrito

Entonces debo ver:



Total de items: 3

Total a pagar: $35.00

Lista de productos con sus cantidades y subtotales



HU-05: Vaciar carrito

Como usuario de la tienda online

Quiero vaciar completamente mi carrito

Para empezar de cero con mi selección de productos

Criterios de Aceptación

CA-05.1: Limpiar todo el carrito



Dado que el carrito contiene varios productos

Cuando vacío el carrito

Entonces el carrito debe quedar completamente vacío

Y el total de items debe ser 0

Y el total a pagar debe ser $0.00

