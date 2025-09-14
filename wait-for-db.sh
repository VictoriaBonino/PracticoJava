#!/bin/sh

# Variables de entorno esperadas: HOST, PORT_BD, DB_USER, DB_PASSWORD
echo "Esperando a que la base de datos esté lista en $DB_HOST:$DB_PORT..."

until PGPASSWORD=$DB_PASSWORD pg_isready -h "$DB_HOST" -p "$DB_PORT" -U "$DB_USER"; do
  echo "Esperando base de datos..."
  sleep 2
done

echo "Base de datos disponible. Iniciando aplicación..."
exec "$@"
