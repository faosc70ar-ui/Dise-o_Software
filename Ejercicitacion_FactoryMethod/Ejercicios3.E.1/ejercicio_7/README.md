# Ejercicio 7 – Generador de elementos de interfaz gráfica adaptativa

## Objetivo
Crear componentes visuales que mantengan un estilo coherente para escritorio o móvil.

## Clases
- `InterfazGrafica`: contrato común para mostrar botón, campo de texto e interacción.
- `InterfazEscritorioOscura` y `InterfazMovilMinimalista`: productos concretos con estilos compatibles.
- `CreadorInterfaz`: declara el método de fábrica y construye la pantalla.
- `CreadorEscritorio` y `CreadorMovil`: crean la interfaz correspondiente.
- `Main`: prueba ambos entornos.

## Qué sucede al ejecutar
Se muestran los controles y las interacciones simuladas de cada entorno. No se crea una ventana gráfica real.

## Captura de ejecución

En la carpeta `capturas` se incluye `ejecucion_terminal.png`, una imagen de la salida del programa al ejecutar `Main.java` desde la terminal.
