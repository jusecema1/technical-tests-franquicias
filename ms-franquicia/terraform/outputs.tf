output "mysql_container_name" {
  description = "MySQL container name. Wait until its Docker health status is healthy before starting the API."
  value       = docker_container.mysql.name
}

output "mysql_jdbc_url_local" {
  description = "JDBC URL for running the application directly on the host."
  value       = "jdbc:mysql://localhost:3306/${var.mysql_database}"
}

output "mysql_jdbc_url_compose" {
  description = "JDBC URL for the application container on the shared Docker network."
  value       = "jdbc:mysql://mysql:3306/${var.mysql_database}"
}
