# Ejercicio 8: Refactorización hacia Inyección de Dependencias

## ¿Qué se implementó?

Se refactorizó el uso de una pasarela de pago Singleton para que los servicios no dependan directamente de llamadas estáticas dentro de su lógica.

### Clases y responsabilidades

- **PasarelaPago:** interfaz que define la operación `procesarPago`.
- **PasarelaPagoSingleton:** implementación concreta que conserva una única instancia mediante un atributo `static final` y un constructor privado.
- **ServicioCompra:** recibe una dependencia `PasarelaPago` por constructor. No crea la pasarela ni busca la instancia global.
- **PasarelaPagoSimulada:** implementación alternativa utilizada para probar el servicio sin utilizar la pasarela real.
- **Main:** obtiene la instancia Singleton, la inyecta en el servicio y comprueba que también se puede utilizar una implementación simulada.

## ¿Qué ocurre al ejecutarse?

1. `Main` solicita dos veces la pasarela Singleton.
2. Ambas referencias apuntan al mismo objeto, por eso la comparación con `==` devuelve `true`.
3. Se crea `ServicioCompra` entregándole la pasarela mediante el constructor.
4. Al realizar una compra, el servicio llama a la operación de la dependencia recibida.
5. Luego se crea otro servicio con `PasarelaPagoSimulada`. La compra se procesa mediante la simulación, sin modificar `ServicioCompra`.

## Concepto principal

Esto aplica **inyección de dependencias por constructor** e **inversión de dependencias**: el servicio depende de una abstracción (`PasarelaPago`) y no de una clase concreta ni de una llamada global a Singleton.

La instancia real sigue siendo única porque su clase conserva el constructor privado y el método `getInstance()`.
