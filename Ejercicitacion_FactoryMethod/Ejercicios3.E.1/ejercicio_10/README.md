# Ejercicio 10 – Sistema empresarial de emisión de comprobantes fiscales

## Objetivo
Crear comprobantes según la jurisdicción, validando los datos antes de permitir su construcción.

## Clases
- `SolicitudFiscal`: contiene país, identificador fiscal, cliente y monto.
- `ComprobanteFiscal`: producto final con atributos inmutables.
- `CreadorComprobanteFiscal`: valida los datos comunes y define los métodos que deben implementar las jurisdicciones.
- `CreadorArgentina` y `CreadorChile`: validan los datos específicos y crean el comprobante correspondiente.
- `RegistroComprobantes`: administra las factorías por país mediante `ConcurrentHashMap`.
- `Main`: registra las factorías y prueba solicitudes válidas e inválidas.

## Seguridad y concurrencia
El método `emitir()` es `final` para mantener el orden de validación. El comprobante utiliza atributos `final` para que sus datos no cambien después de crearse. El registro usa `ConcurrentHashMap` para permitir accesos concurrentes.

## Importante
Los códigos de autorización y sellos digitales son ficticios. Este ejercicio no implementa criptografía real, firma digital, XML fiscal, CAE ni conexión con organismos tributarios. No debe utilizarse para emitir comprobantes legales.

## Qué sucede al ejecutar
Se generan dos comprobantes de demostración y luego se rechaza una solicitud sin identificador fiscal.

## Captura de ejecución

En la carpeta `capturas` se incluye `ejecucion_terminal.png`, una imagen de la salida del programa al ejecutar `Main.java` desde la terminal.
