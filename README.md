# technical-tests-franquicias

## Productos con mayor stock por sucursal

`GET /franquicia/{franquiciaId}/productos/mayor-stock` devuelve el producto o
los productos con mayor cantidad por sucursal para la franquicia indicada. Si
hay empate en una sucursal, se incluyen todos los productos empatados.

Cada elemento incluye el identificador y nombre de la sucursal, además de los
datos del producto (`id`, `nombre` y `cantidad`). Las sucursales sin productos
no se incluyen en el resultado.