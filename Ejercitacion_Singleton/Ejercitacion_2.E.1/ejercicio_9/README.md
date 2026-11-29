# Ejercicio 9: Sistema de Monitoreo de Métricas de Rendimiento

## ¿Qué se implementó?

Se creó un colector centralizado de métricas utilizando un Singleton basado en `enum`, estructuras concurrentes y contadores eficientes.

### Clases y estructuras utilizadas

- **MonitorMetricas:** enum Singleton que contiene el colector único.
- **ConcurrentHashMap:** almacena las métricas y permite consultar o actualizar el mapa desde distintos hilos.
- **ConcurrentLinkedQueue:** conserva el orden en que se agregaron los nombres de las métricas.
- **LongAdder:** acumula contadores y latencias totales con buena eficiencia cuando hay varios hilos incrementando.
- **AtomicLong:** mantiene la latencia máxima mediante operaciones atómicas.
- **Metrica:** clase interna que agrupa los datos de cada métrica.
- **Main:** registra ejemplos y exporta el resumen.

## ¿Qué ocurre al ejecutarse?

1. Se obtiene `MonitorMetricas.INSTANCE`, que representa la única instancia.
2. Se registran operaciones para peticiones HTTP y consultas a la base de datos.
3. Cada operación incrementa su contador y acumula la latencia.
4. Se registra también un contador de errores.
5. `exportarResumen()` devuelve un texto con la cantidad de operaciones, latencia total, promedio y máxima de cada métrica.
6. Se comprueba la cantidad de métricas almacenadas y que otra referencia apunta al mismo Singleton.

## Control de concurrencia

El mapa y la cola son estructuras concurrentes. Los contadores usan `LongAdder`, que reduce la contención cuando varios hilos incrementan valores al mismo tiempo.

La sección `synchronized` se utiliza solamente cuando hay que crear una métrica nueva y controlar la capacidad. Las actualizaciones habituales de métricas existentes no necesitan entrar en esa sección.

## Control de memoria

Se establece un máximo de 100 nombres de métricas. Cuando se necesita registrar una métrica nueva y ya se alcanzó el límite, se retira la métrica más antigua.

**Importante:** esta política limita la cantidad de métricas distintas, no la cantidad de operaciones acumuladas. Al retirar una métrica se descartan sus datos históricos. Es una estrategia sencilla de capacidad para el ejercicio, no un sistema de almacenamiento histórico permanente.

El resumen es una fotografía aproximada si otros hilos están modificando métricas al mismo tiempo.
