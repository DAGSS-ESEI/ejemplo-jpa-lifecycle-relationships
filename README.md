# JPA Entity Relationships Lifecycle

Este es un ejemplo básico de JPA que demuestra la gestión del ciclo de vida de las entidades en relaciones utilizando `cascade` y `orphanRemoval`.

## Ejecución

Para compilar y ejecutar los ejemplos:

```bash
mvn compile exec:java -Dexec.mainClass="example.Ejemplo1"
mvn compile exec:java -Dexec.mainClass="example.Ejemplo2"
```

## Ejemplo 1

- Comprende y ejecuta `Ejemplo1.java` y analiza el resultado.
- Repite la prueba con `cascade = CascadeType.ALL` en la entidad `Usuario`.

## Ejemplo 2

- Comprende y ejecuta `Ejemplo2.java` y analiza el resultado.
- Repite la prueba con `orphanRemoval = true` en la entidad `Usuario`.

