# Backend - Acceso Seguro (Despliegue en AWS EC2)

Rama dedicada al despliegue en servidor AWS EC2 (Ubuntu 24.04) con Nginx y MySQL.

## URL Pública en Producción
- **Aplicación Web y API Gateway:** http://98.80.11.66

## Arquitectura en el servidor AWS
- **Nginx (Puerto 80):** Sirve el frontend compilado en \/var/www/acceso-seguro\ y redirige las rutas \/auth\, \/api\, \/edificios\ y \/personas\ hacia \http://127.0.0.1:8080\.
- **API Gateway (Puerto 8080):** \gateway.jar\
- **Auth Service (Puerto 8081):** \uth-service-0.0.1-SNAPSHOT.jar\
- **Edificio Service (Puerto 8082):** \Edificio-0.0.1-SNAPSHOT.jar\
- **Base de datos:** MySQL 8 (\Acceso_db\)
