# Ejercicio 3 - Registro automático de auditoría

## Objetivo
Informar una modificación de empleado a dos receptores: consola y archivo.

## Clases
- `ObservadorAuditoria`: interfaz común de los auditores.
- `SistemaEmpleados`: sujeto observable; modifica los datos y notifica sin conocer las clases concretas.
- `RegistroConsola`: imprime el evento.
- `RegistroArchivo`: agrega el evento al archivo `auditoria.txt`.
- `Main`: registra ambos auditores, realiza modificaciones y muestra la desuscripción.

## Ejecución
```bash
javac -d out src/observer/ejercicio03/*.java
java -cp out observer.ejercicio03.Main
```

El archivo `auditoria.txt` se crea en la carpeta desde la que se ejecuta el comando. Se abre en modo append para conservar registros anteriores.
