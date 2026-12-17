# ProyectoED

Sistema de inventario y ventas en Java (consola) para Estructura de Datos, UTP, grupo 9S3211.
Sin colecciones de Java: el árbol, la lista, la cola del recorrido por niveles y el ordenamiento están hechos a mano.

| Parte | Clases | Responsable |
|---|---|---|
| Productos: árbol binario de búsqueda | `Producto`, `NodoArbol`, `ArbolBST` | Daniel Rodríguez |
| Ventas: lista enlazada y burbuja | `Venta`, `NodoVenta`, `ListaVentas` | Moisés Fuentes |
| Archivos | `Persistencia` | Yalineth Ortega |
| Menú e integración | `Main`, `Consola` | Jair Morales |
| Pruebas y Big-O | `Pruebas/PruebasEstructuras` | Antony Ortiz |

## Compilar y ejecutar

Abrir la terminal en esta carpeta (el programa lee y escribe en `Data/`):

```
javac -encoding UTF-8 -d out Src/*.java Pruebas/*.java
java -Dstdout.encoding=UTF-8 -cp out Main
java -Dstdout.encoding=UTF-8 -cp out PruebasEstructuras
```

`PruebasEstructuras` ejecuta los casos P-01 a P-24 contra las clases reales: 24 de 24 pasan.

## Archivos de datos

- `Data/productos.txt`: `id,nombre,precio,stock`, sin encabezado. El árbol se guarda en PreOrden para conservar su forma al recargar.
- `Data/ventas.csv`: encabezado `id,codeProduct,cant,precio`. El total se recalcula como cant × precio.
- Los demás archivos de `Data/` son de prueba (vacío, mal formado, duplicados, ordenados).

Main carga los dos archivos al iniciar y los guarda con la opción 13 o al salir con 0.

## Presentación

`Presentacion/Presentacion_ED.html` es un solo archivo y se abre en el navegador sin internet.
Avanzar con las flechas o Espacio, F para pantalla completa.
