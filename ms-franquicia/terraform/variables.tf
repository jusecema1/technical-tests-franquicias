variable "mysql_database" {
  description = "MySQL database name."
  type        = string
  default     = "appdb"
}

variable "mysql_user" {
  description = "Application database user."
  type        = string
  default     = "franquicia"
}

variable "mysql_password" {
  description = "Application database password. Use a stronger value outside local development."
  type        = string
  sensitive   = true
  default     = "franquicia_dev"
}

variable "mysql_root_password" {
  description = "MySQL root password. Use a stronger value outside local development."
  type        = string
  sensitive   = true
  default     = "root_dev"
}
