# Guía #2 — Sesiones 3 y 4 — Taller de Programación

Estructuras de datos avanzadas (LinkedList, Stack, Queue, BST) implementadas desde
cero en Java con Generics, con análisis de complejidad Big-O, benchmarks de
rendimiento y 24 pruebas unitarias (JUnit 5 + AssertJ).

## Estructura del proyecto

- `src/estructuras/` — implementaciones de MyLinkedList, MyStack, MyQueue, MyBST
- `src/integracion/` — caso de uso integrando las 4 estructuras (cola de soporte)
- `src/benchmark/` — medición de rendimiento con System.nanoTime()
- `test/estructuras/` — 24 pruebas unitarias (6 por estructura)

## Correr las pruebas localmente

```
javac -cp "junit-platform-console-standalone-1.10.2.jar:assertj-core-3.25.3.jar" -d out $(find src test -name "*.java")
java -jar junit-platform-console-standalone-1.10.2.jar --class-path "out:assertj-core-3.25.3.jar" --scan-class-path out --details=tree
```

## CI/CD

Las 24 pruebas corren automáticamente en cada push mediante GitHub Actions
(`.github/workflows/ci.yml`).
