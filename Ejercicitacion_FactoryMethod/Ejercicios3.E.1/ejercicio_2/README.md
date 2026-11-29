# Ejercicio 2 – Creador de conexiones a motores de base de datos

## Objetivo
Crear conexiones de prueba para SQLite y PostgreSQL usando una interfaz común y creadores especializados.

## Clases
- `ConexionBD`: contrato común.
- `ConexionSQLite` y `ConexionPostgreSQL`: implementaciones concretas.
- `CreadorConexion`: declara el método de fábrica y permite probar la conexión.
- `CreadorSQLite` y `CreadorPostgreSQL`: crean cada tipo de conexión.
- `Main`: selecciona el creador que se va a utilizar.

## Qué sucede al ejecutar
Se simula una consulta de prueba para ambos motores. No se establece una conexión real ni hace falta instalar una base de datos.

## Captura de ejecución

En la carpeta `capturas` se incluye `ejecucion_terminal.png`, una imagen de la salida del programa al ejecutar `Main.java` desde la terminal.
