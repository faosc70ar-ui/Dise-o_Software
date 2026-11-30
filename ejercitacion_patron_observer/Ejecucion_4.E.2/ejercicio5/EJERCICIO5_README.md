# Ejercicio 5 — Patrón Observer

## Objetivo
Hacer que persianas y luces reaccionen a las mediciones de un sensor de luz.

## Clases principales
- `LuzObserver.java`
- `SensorLuz.java`
- `Persianas.java`
- `LucesInteriores.java`
- `Main.java`

## Ejecución
Desde la carpeta raíz `Observer_Ejercicios_Resueltos`, compilá todos los ejercicios:

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
```

Ejecutá este ejercicio:

```bash
java -cp out ejercicios.ejercicio5.Main
```

En Windows PowerShell, si no tenés `find`, podés compilar desde la carpeta raíz con:

```powershell
$sources = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $sources
java -cp out ejercicios.ejercicio5.Main
```

## Cómo funciona
El sujeto mantiene una lista de observadores. Cuando ocurre el evento correspondiente, recorre una copia de esa lista y llama al método definido por la interfaz común. Así, el sujeto no necesita conocer las clases concretas que reciben las notificaciones.
