
# Outputs
output "backend_ip" {
  value = aws_instance.backend_server.public_ip
}

output "database_ip" {
  value = aws_instance.database_server.public_ip
}
