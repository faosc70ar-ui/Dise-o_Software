# Ejercicio 10: Contenedor de Estado Global y Auditoría de Seguridad

## ¿Qué se implementó?

Se desarrolló un auditor centralizado que registra eventos de seguridad de forma ordenada y evita que los registros puedan modificarse desde el exterior.

### Clases y responsabilidades

- **AuditorSeguridad:** enum Singleton responsable de recibir, ordenar y conservar los eventos.
- **EventoAuditoria:** objeto inmutable que representa un registro de auditoría.
- **Main:** registra eventos, consulta la cantidad almacenada y muestra la traza completa.

## ¿Qué ocurre al ejecutarse?

1. `Main` obtiene `AuditorSeguridad.INSTANCE`.
2. Se registran tres eventos con identificador de sesión, operador, acción, detalle y marca temporal.
3. Cada evento recibe un identificador secuencial.
4. El auditor conserva los eventos en el orden en que fueron registrados.
5. Se consulta la cantidad total de registros.
6. Se obtiene una copia no modificable de la traza y se muestran todos sus eventos.
7. Se solicita nuevamente el Singleton para comprobar que sigue siendo la misma instancia.

## Seguridad y consistencia

- **Singleton enum:** la JVM garantiza una única instancia del auditor. Los enum también tienen protección especial frente a la serialización y a la creación reflectiva de nuevas instancias.
- **ReentrantLock:** protege las operaciones que modifican o consultan la lista, evitando que varios hilos alteren simultáneamente la traza.
- **Identificador secuencial:** permite identificar cada evento y conocer el orden exacto de registro.
- **Marca temporal creciente:** si el reloj del sistema devuelve una hora igual o anterior a la última registrada, se utiliza la marca temporal anterior más un nanosegundo.
- **Evento inmutable:** sus atributos son `private final`, no tiene setters y la clase es `final`.
- **Traza protegida:** el método devuelve una copia no modificable, no la lista interna original.

## Consideración importante

La secuencia representa el orden en que el auditor recibe y registra los eventos, no necesariamente el instante en que cada operador inició la acción. La lista permanece en memoria durante la ejecución del proceso; no es un almacenamiento persistente ni una protección criptográfica contra un administrador que controle la memoria o el proceso.
