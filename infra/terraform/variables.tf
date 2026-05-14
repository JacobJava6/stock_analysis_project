variable "aws_region" {
  description = "AWS region where resources will be created"
  type        = string
  default     = "us-east-1"
}

variable "backend_instance_type" {
  description = "Instance type for Backend Spring Boot server"
  type        = string
  default     = "t2.micro"
}

variable "database_instance_type" {
  description = "Instance type for Database server"
  type        = string
  default     = "t2.micro"
}

variable "key_name" {
  description = "SSH key pair name"
  type        = string
  default     = "user"
}

variable "environment" {
  description = "Environment name"
  type        = string
  default     = "dev"
}

variable "db_user" {
  description = "Oracle DB username"
  type        = string
  sensitive   = true
}

variable "db_pass" {
  description = "Oracle DB password"
  type        = string
  sensitive   = true
}

variable "finnhub_api_key" {
  description = "Finnhub API key"
  type        = string
  sensitive   = true
}