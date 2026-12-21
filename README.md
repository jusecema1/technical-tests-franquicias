# technical-tests-franquicias

## Requisitos

- Java 25
- Terraform >= 1.5 (para aprovisionar MySQL local)
- Docker y Docker Compose v2

## Ejecución local

Terraform aprovisiona MySQL en Docker junto con un volumen persistente y la
red que compartirá con la API. Desde la raíz del repositorio:

```bash
cd ms-franquicia/terraform
terraform init
terraform apply
```

Confirma la operación cuando Terraform lo solicite. Espera a que MySQL esté
listo antes de iniciar la aplicación:

```bash
docker inspect --format='{{.State.Health.Status}}' franquicia-mysql
```

Cuando el comando indique `healthy`, inicia la API localmente desde
`ms-franquicia/` (requiere Java 25):

```bash
cd ms-franquicia
./mvnw spring-boot:run
```

La aplicación se conecta a `localhost:3306/appdb` usando los valores locales
por defecto de `application.yml`. La API estará disponible en
`http://localhost:8081`.

Para detener la aplicación, usa `Ctrl+C`. Para destruir el contenedor y la red
de MySQL, desde la raíz del repositorio ejecuta:

```bash
cd ms-franquicia/terraform
terraform destroy
```

El volumen conserva los datos al reiniciar o recrear el contenedor. Ten en
cuenta que `terraform destroy` elimina también el volumen y sus datos.

## Ejecución de la API con Docker Compose

Primero aprovisiona MySQL con Terraform siguiendo los pasos anteriores y
espera hasta que esté `healthy`. Luego, desde `ms-franquicia/`, construye y
levanta la aplicación:

```bash
cd ms-franquicia
docker compose up --build
```

La API estará disponible en `http://localhost:8081` y Swagger UI en
`http://localhost:8081/swagger-ui.html`. Detén la aplicación con `Ctrl+C` o
`docker compose down`. El contenedor MySQL y su volumen son independientes de
Compose: se conservan aunque se detenga la aplicación y se eliminan al ejecutar
`terraform destroy`.

Los valores predeterminados son solo para desarrollo local. No guardes
credenciales reales en archivos `.tfvars` versionados; Terraform almacena
valores sensibles en el estado local, que está excluido de Git.
Si personalizas las variables `mysql_*` de Terraform, configura los valores
correspondientes en `SPRING_DATASOURCE_URL`,
`SPRING_DATASOURCE_USERNAME` y `SPRING_DATASOURCE_PASSWORD` al ejecutar la
aplicación localmente o Compose.

## Productos con mayor stock por sucursal

`GET /franquicia/{franquiciaId}/productos/mayor-stock` devuelve el producto o
los productos con mayor cantidad por sucursal para la franquicia indicada. Si
hay empate en una sucursal, se incluyen todos los productos empatados.

Cada elemento incluye el identificador y nombre de la sucursal, además de los
datos del producto (`id`, `nombre` y `cantidad`). Las sucursales sin productos
no se incluyen en el resultado.