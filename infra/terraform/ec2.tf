# Backend Server
resource "aws_instance" "backend_server" {
  ami             = data.aws_ami.ubuntu.id
  instance_type   = var.backend_instance_type
  key_name        = var.key_name
  security_groups = [aws_security_group.app_sg.name]

  user_data = <<-EOF
              #!/bin/bash
              apt-get update -y
              EOF

  tags = {
    Name        = "${var.environment}-backend-server"
    Type        = "backend"
    Environment = var.environment
    Role        = "springboot"
  }
}

# Database Server
resource "aws_instance" "database_server" {
  ami             = data.aws_ami.ubuntu.id
  instance_type   = var.database_instance_type
  key_name        = var.key_name
  security_groups = [aws_security_group.db_sg.name]

  user_data = <<-EOF
              #!/bin/bash
              apt-get update -y
              EOF

  tags = {
    Name        = "${var.environment}-database-server"
    Type        = "database"
    Environment = var.environment
    Role        = "oracle"
  }
}