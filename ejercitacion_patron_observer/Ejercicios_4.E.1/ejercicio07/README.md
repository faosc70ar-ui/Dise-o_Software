# Ejercicio 7 - Suscripción a canales de noticias

## Objetivo
Enviar cada noticia únicamente a los lectores suscritos a su categoría.

## Clases
- `Noticia`: contiene categoría y título.
- `ObservadorNoticias`: interfaz común de los lectores.
- `Lector`: recibe y muestra una noticia.
- `PortalNoticias`: mantiene una lista de lectores por categoría y distribuye cada publicación.
- `Main`: suscribe lectores a Tecnología y Deportes y publica noticias de ambas categorías.

## Ejecución
```bash
javac -d out src/observer/ejercicio07/*.java
java -cp out observer.ejercicio07.Main
```

Se utiliza un `HashMap`: la categoría es la clave y la lista de observadores es el valor. Así, al publicar, se consulta solo la lista de esa categoría.
