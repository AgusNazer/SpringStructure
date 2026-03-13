# Springapp Docker

Este proyecto incluye una configuracion para correr la API Spring Boot y MySQL con Docker Compose.

## Servicios

- `api`: aplicacion Spring Boot en `http://localhost:8080`
- `db`: MySQL 8.4 con base `springapp`

## Variables de entorno

Puedes copiar el ejemplo y ajustar valores:

```zsh
cp .env.example .env
```

Variables usadas:

- `MYSQL_DATABASE` (default: `springapp`)
- `MYSQL_USER` (default: `agus`)
- `MYSQL_PASSWORD` (default: `admin`)
- `MYSQL_ROOT_PASSWORD` (default: `rootadmin`)

## Levantar el stack

```zsh
docker compose up -d --build
```

## Verificar

```zsh
docker compose ps
curl http://localhost:8080/api/patients
```

## Bajar servicios

```zsh
docker compose down
```

