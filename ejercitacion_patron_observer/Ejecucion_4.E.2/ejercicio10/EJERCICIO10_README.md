# Ejercicio 10 — Patrón Observer

## Objetivo
Notificar cambios de riesgo en orden secuencial, registrar éxitos y errores y proteger las suscripciones ante concurrencia.

## Clases principales
- `NivelRiesgo.java`
- `Cuenta.java`
- `RiesgoObserver.java`
- `ResultadoAuditoria.java`
- `GestorRiesgo.java`
- `SubsistemaAML.java`
- `AnalisisLegal.java`
- `NotificacionRegulatoria.java`
- `Main.java`

## Ejecución
Desde la carpeta raíz `Observer_Ejercicios_Resueltos`, compilá todos los ejercicios:

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
```

Ejecutá este ejercicio:

```bash
java -cp out ejercicios.ejercicio10.Main
```

En Windows PowerShell, si no tenés `find`, podés compilar desde la carpeta raíz con:

```powershell
$sources = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $sources
java -cp out ejercicios.ejercicio10.Main
```

## Cómo funciona
El sujeto mantiene una lista de observadores. Cuando ocurre el evento correspondiente, recorre una copia de esa lista y llama al método definido por la interfaz común. Así, el sujeto no necesita conocer las clases concretas que reciben las notificaciones.
