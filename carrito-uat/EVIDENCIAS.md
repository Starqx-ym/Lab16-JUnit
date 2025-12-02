![alt text](image.png)
![alt text](image-1.png)
Aspectos Positivos

Todas las funcionalidades principales están implementadas y funcionando
Las validaciones de entrada previenen errores comunes del usuario
Los cálculos de totales y subtotales son precisos
El manejo de errores es consistente y claro
La estructura del código es clara y mantenible

Observaciones Técnicas

El sistema utiliza LinkedHashMap para mantener el orden de inserción de productos
Las validaciones lanzan IllegalArgumentException con mensajes descriptivos
Los métodos de cálculo utilizan Streams de Java para mayor legibilidad
Se mantiene inmutabilidad en la clase Product para evitar cambios accidentales

Posibles Mejoras Futuras

Implementar persistencia de datos (base de datos)
Agregar funcionalidad de descuentos y cupones
Implementar límites de stock por producto
Agregar validación de disponibilidad de productos
Crear interfaz gráfica de usuario (GUI o web)
Implementar autenticación de usuarios
Agregar histórico de compras

