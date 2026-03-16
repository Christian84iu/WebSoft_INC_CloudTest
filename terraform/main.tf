resource "awss3bucket" "frontend" {
  bucket = "websoft-frontend"
  acl    = "public-read"
}


hcl
resource "awssecuritygroup" "backend_sg" {
  name        = "backend-sg"
  description = "Allow ALB traffic"
  
  ingress {
    from_port   = 8080
    to_port     = 8080
    protocol    = "tcp"
    securitygroups = [awssecuritygroup.albsg.id]
  }
}