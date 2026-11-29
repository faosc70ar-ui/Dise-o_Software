# Ejercicio 9 – Fábrica avanzada de conectores IoT para telemetría

## Objetivo
Crear conectores MQTT, HTTP y CoAP, validar su configuración, manejar errores y permitir registrar nuevas factorías durante la ejecución.

## Clases
- `ConfiguracionIoT`: contiene dirección y credenciales.
- `ConectorIoT`: interfaz común para conectar, desconectar y consultar protocolo.
- `ConectorMQTT`, `ConectorHTTP` y `ConectorCoAP`: implementan cada protocolo.
- `CreadorConectorIoT`: declara el método de fábrica y permite iniciar el conector.
- `CreadorMQTT`, `CreadorHTTP` y `CreadorCoAP`: crean los conectores concretos.
- `RegistroFactorias`: permite registrar y buscar creadores en tiempo de ejecución.
- `MonitorIoT`: cuenta los inicios de cada protocolo.
- `Main`: registra, inicia y desconecta conectores, y muestra métricas.

## Concurrencia y errores
`ConcurrentHashMap` permite consultar y modificar el registro de forma segura ante accesos concurrentes. `LongAdder` sirve para contadores que pueden recibir incrementos desde varios hilos. Los errores durante el inicio se capturan y se vuelven a lanzar como `IllegalStateException`, conservando la causa.

## Qué sucede al ejecutar
Se registran tres factorías, se inician los conectores de ejemplo, se cierran y se muestran las métricas. No se realiza una conexión de red real; es una simulación del ciclo de vida.

## Captura de ejecución

En la carpeta `capturas` se incluye `ejecucion_terminal.png`, una imagen de la salida del programa al ejecutar `Main.java` desde la terminal.
