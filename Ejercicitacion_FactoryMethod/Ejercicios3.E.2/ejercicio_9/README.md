# Ejercicio 9: Fábrica Avanzada de Sensores Ambientales para IoT

## Objetivo
Aplicar Factory Method para separar la creación de objetos de su utilización, siguiendo los requisitos del enunciado.

## Archivos
- `ConfiguracionSensor.java`
- `Sensor.java`
- `SensorBase.java`
- `SensorModBus.java`
- `SensorI2C.java`
- `SensorSPI.java`
- `CreadorSensor.java`
- `CreadorModBus.java`
- `CreadorI2C.java`
- `CreadorSPI.java`
- `RegistroFactorias.java`
- `Metricas.java`
- `Main.java`

## Ejecución
Desde la carpeta raíz:

```bash
javac -d out ejercicio_9/*.java
java -cp out ejercicio_9.Main
```

## Captura de terminal
La carpeta `capturas` contiene una imagen de la salida de `Main.java`.

## Aclaración
Las conexiones de almacenamiento, las alertas a archivo, la interfaz, los sensores y los documentos se muestran con fines didácticos. El ejercicio 10 genera hashes de demostración; no produce firmas digitales oficiales ni títulos con validez legal.
