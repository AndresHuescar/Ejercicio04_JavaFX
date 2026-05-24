# Ejercicio 4 - JavaFX

## Descripción

Este proyecto corresponde al ejercicio 4 del bloque BC5 de JavaFX.

El objetivo del ejercicio es crear una interfaz gráfica utilizando dos layouts diferentes:

- `HBox` para colocar dos botones en horizontal.
- `VBox` para colocar un tercer botón debajo de los anteriores.

## Tecnologías utilizadas

- Java
- JavaFX
- Maven
- IntelliJ IDEA

## Funcionamiento

La aplicación muestra una ventana con tres botones.

Los dos primeros botones aparecen colocados en la misma fila de forma horizontal gracias al layout `HBox`.

El tercer botón aparece debajo de los dos anteriores gracias al layout `VBox`.

## Conceptos utilizados

- `Application`: clase base para crear aplicaciones JavaFX.
- `Stage`: ventana principal de la aplicación.
- `Scene`: contenido visual de la ventana.
- `Button`: control gráfico para crear botones.
- `HBox`: layout que organiza elementos de forma horizontal.
- `VBox`: layout que organiza elementos de forma vertical.

## Estructura del proyecto

```text
Ejercicio04_JavaFX
 ├── pom.xml
 └── src
     └── main
         └── java
             └── org
                 └── example
                     └── Main.java
```

## Cómo ejecutar el proyecto

Para ejecutar el proyecto desde IntelliJ IDEA:

1. Abrir el proyecto en IntelliJ.
2. Sincronizar el archivo `pom.xml` con Maven.
3. Abrir el panel Maven.
4. Ejecutar:

```bash
mvn javafx:run
```

## Autor

Andrés Huéscar Fernández
