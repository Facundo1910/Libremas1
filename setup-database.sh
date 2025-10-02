#!/bin/bash

# Script para configurar la base de datos PostgreSQL para LibreMas
# Ejecutar con: chmod +x setup-database.sh && ./setup-database.sh

echo "🚀 Configurando base de datos PostgreSQL para LibreMas..."

# Verificar si PostgreSQL está instalado
if ! command -v psql &> /dev/null; then
    echo "❌ PostgreSQL no está instalado. Instalando..."
    sudo apt update
    sudo apt install -y postgresql postgresql-contrib
    echo "✅ PostgreSQL instalado correctamente"
else
    echo "✅ PostgreSQL ya está instalado"
fi

# Verificar si el servicio está ejecutándose
if ! sudo systemctl is-active --quiet postgresql; then
    echo "🔄 Iniciando servicio PostgreSQL..."
    sudo systemctl start postgresql
    sudo systemctl enable postgresql
    echo "✅ Servicio PostgreSQL iniciado"
else
    echo "✅ Servicio PostgreSQL ya está ejecutándose"
fi

# Ejecutar script SQL
echo "📝 Ejecutando script de configuración de base de datos..."
sudo -u postgres psql -f setup-database.sql

if [ $? -eq 0 ]; then
    echo "✅ Base de datos configurada correctamente"
    echo ""
    echo "📋 Información de conexión:"
    echo "   Host: localhost"
    echo "   Puerto: 5432"
    echo "   Base de datos: libremas_db"
    echo "   Usuario: libremas_user"
    echo "   Contraseña: libremas_password"
    echo ""
    echo "🎉 ¡Configuración completada! Ahora puedes ejecutar la aplicación con:"
    echo "   mvn spring-boot:run"
else
    echo "❌ Error al configurar la base de datos"
    exit 1
fi
