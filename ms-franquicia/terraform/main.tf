resource "docker_image" "mysql" {
  name         = "mysql:8.4"
  keep_locally = true
}

resource "docker_network" "app" {
  name = "franquicia-network"
}

resource "docker_volume" "mysql_data" {
  name = "franquicia-mysql-data"
}

resource "docker_container" "mysql" {
  name  = "franquicia-mysql"
  image = docker_image.mysql.image_id

  env = [
    "MYSQL_DATABASE=${var.mysql_database}",
    "MYSQL_USER=${var.mysql_user}",
    "MYSQL_PASSWORD=${var.mysql_password}",
    "MYSQL_ROOT_PASSWORD=${var.mysql_root_password}",
  ]

  ports {
    internal = 3306
    external = 3306
  }

  volumes {
    volume_name    = docker_volume.mysql_data.name
    container_path = "/var/lib/mysql"
  }

  networks_advanced {
    name    = docker_network.app.name
    aliases = ["mysql"]
  }

  healthcheck {
    test         = ["CMD", "mysqladmin", "ping", "--host=localhost", "--silent"]
    interval     = "10s"
    timeout      = "5s"
    retries      = 10
    start_period = "30s"
  }

  restart = "unless-stopped"
}
