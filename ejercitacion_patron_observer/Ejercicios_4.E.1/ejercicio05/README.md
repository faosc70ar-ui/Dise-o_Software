# Ejercicio 5 - Monitor de sensores de humo

## Objetivo
Un sensor de una ubicación determinada alerta a la central, los rociadores y conserjería.

## Clases
- `ObservadorEmergencia`: interfaz que define cómo recibir una alerta.
- `SensorHumo`: sujeto observable con ubicación y lista de receptores.
- `CentralAlarmas`, `Rociadores` y `Conserjeria`: observadores concretos.
- `Main`: crea dos sensores y conecta los mismos sistemas de respuesta a ambos.

## Ejecución
```bash
javac -d out src/observer/ejercicio05/*.java
java -cp out observer.ejercicio05.Main
```

El ejemplo activa el sensor de la planta 1. Los tres sistemas reciben la ubicación exacta. Para agregar otro receptor basta con crear otra clase que implemente `ObservadorEmergencia` y suscribirla.
