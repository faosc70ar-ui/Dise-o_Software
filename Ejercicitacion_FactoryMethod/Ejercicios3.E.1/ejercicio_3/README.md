# Ejercicio 3 – Sistema de notificaciones multiplataforma

## Objetivo
Enviar mensajes mediante correo electrónico o SMS utilizando un contrato común.

## Clases
- `Notificacion`: interfaz con el método `enviar`.
- `NotificacionCorreo` y `NotificacionSMS`: implementan cada canal.
- `CreadorNotificacion`: declara el método de fábrica.
- `CreadorCorreo` y `CreadorSMS`: crean el canal correspondiente.
- `ServicioNotificaciones`: consume los creadores sin depender de los productos concretos.
- `Main`: realiza las pruebas.

## Qué sucede al ejecutar
Se simula el envío de un mensaje por correo y otro por SMS. No se conecta a ningún servidor externo.

## Captura de ejecución

En la carpeta `capturas` se incluye `ejecucion_terminal.png`, una imagen de la salida del programa al ejecutar `Main.java` desde la terminal.
