Detalle de Casos de Prueba

CA-01: Agregar primer producto al carrito vacío

Objetivo: Verificar que un usuario puede agregar un producto a un carrito vacío.

Pre-condiciones:

El carrito está vacío

Existe un producto "A" con precio $10.00

Pasos:

Crear un carrito vacío

Crear producto A con precio $10.00

Agregar producto A con cantidad 1 al carrito

Verificar el estado del carrito

Resultado esperado:

getTotalItems() retorna 1

getTotalAmount() retorna 10.0

isEmpty() retorna false

CA-02: Agregar más unidades del mismo producto

Objetivo: Verificar que al agregar un producto que ya existe, se incrementa su cantidad.

Pre-condiciones:

El carrito contiene Producto A x1

Pasos:

Crear carrito con Producto A x1

Agregar 2 unidades más del Producto A

Verificar el estado del carrito

Resultado esperado:

getTotalItems() retorna 3

getTotalAmount() retorna 30.0

El producto A tiene cantidad 3

CA-03: Actualizar cantidad de producto existente

Objetivo: Verificar que se puede cambiar la cantidad de un producto existente.

Pre-condiciones:

El carrito contiene Producto A x1

Pasos:

Crear carrito con Producto A x1

Actualizar cantidad del Producto A a 3

Verificar el estado del carrito

Resultado esperado:

getTotalItems() retorna 3

getTotalAmount() retorna 30.00

CA-04: Actualizar cantidad de producto inexistente

Objetivo: Verificar que el sistema valida que el producto existe antes de actualizar.

Pre-condiciones:

El carrito está vacío o no contiene el Producto X

Pasos:

Crear un carrito

Intentar actualizar cantidad de un producto que no existe

Capturar la excepción

Resultado esperado:

Se lanza IllegalArgumentException

El mensaje contiene "no está en el carrito"

CA-05: Eliminar producto existente del carrito

Objetivo: Verificar que un usuario puede eliminar un producto del carrito.

Pre-condiciones:

El carrito contiene Producto A x1

Pasos:

Crear carrito con Producto A x1

Eliminar Producto A del carrito

Verificar el estado del carrito

Resultado esperado:

isEmpty() retorna true

getTotalItems() retorna 0

getTotalAmount() retorna 0.0

CA-06: Eliminar producto inexistente

Objetivo: Verificar que el sistema valida que el producto existe antes de eliminar.

Pre-condiciones:

El carrito está vacío

Pasos:

Crear un carrito vacío

Intentar eliminar un producto inexistente

Capturar la excepción

Resultado esperado:

Se lanza IllegalArgumentException

El mensaje contiene "no está en el carrito"

CA-07: Ver resumen con múltiples productos

Objetivo: Verificar que los cálculos son correctos con múltiples productos.

Pre-condiciones:

Existen productos A ($10) y B ($15)

Pasos:

Crear carrito vacío

Agregar Producto A x2

Agregar Producto B x1

Verificar totales

Resultado esperado:

getTotalItems() retorna 3

getTotalAmount() retorna 35.0

getItems() contiene 2 elementos (A y B)

CA-08: Vaciar carrito con productos

Objetivo: Verificar que se puede limpiar completamente el carrito.

Pre-condiciones:

El carrito contiene varios productos

Pasos:

Crear carrito con productos

Ejecutar clear()

Verificar el estado del carrito

Resultado esperado:

isEmpty() retorna true

getTotalItems() retorna 0

getTotalAmount() retorna 0.0

CA-09: Agregar producto con cantidad negativa

Objetivo: Verificar validación de cantidad negativa.

Pre-condiciones:

Carrito creado

Pasos:

Intentar agregar producto con cantidad -1

Capturar la excepción

Resultado esperado:

Se lanza IllegalArgumentException

El mensaje contiene "debe ser mayor que cero"

CA-10: Agregar producto con cantidad cero

Objetivo: Verificar validación de cantidad cero.

Pre-condiciones:

Carrito creado

Pasos:

Intentar agregar producto con cantidad 0

Capturar la excepción

Resultado esperado:

Se lanza IllegalArgumentException

El mensaje contiene "debe ser mayor que cero"

