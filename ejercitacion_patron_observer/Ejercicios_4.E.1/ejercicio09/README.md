# Ejercicio 9 - Bus centralizado de eventos

## Objetivo
Publicar eventos por tipo y entregarlos únicamente a los servicios suscritos a ese tipo.

## Clases
- `Evento`: contiene tipo y datos del evento.
- `ObservadorEvento`: interfaz común de los servicios.
- `BusEventos`: mantiene listas por tipo en un `HashMap`, permite suscribir y cancelar, y distribuye eventos.
- `ServicioUsuarios` y `ServicioPagos`: receptores concretos.
- `ObservadorConError`: simula un receptor que falla.
- `Main`: registra servicios y publica dos tipos de evento.

## Ejecución
```bash
javac -d out src/observer/ejercicio09/*.java
java -cp out observer.ejercicio09.Main
```

El bus sincroniza las operaciones sobre las suscripciones y copia la lista antes de notificar. Cada observador se ejecuta dentro de su propio `try-catch`, por lo que un error no impide continuar con los demás.

Nota: la notificación es secuencial en este ejemplo; el ejercicio se resuelve como simulación local de un bus de eventos, no como un sistema real de microservicios ni como ejecución asíncrona en red.
