# Uso de una Pila (Stack) con nodos enlazados — Caso: Undo en un editor

Caso real propuesto:

- Problema: Implementar la funcionalidad "Undo" en un editor de texto simple.
- Justificación LIFO: las acciones del usuario deben deshacerse en orden inverso al que se realizaron. La última acción debe revertirse primero — esto es exactamente la política Last-In, First-Out.

Qué incluye esta entrega:

- `Stack.java`: Implementación de una pila genérica usando nodos enlazados (no se usan estructuras nativas).
- `Main.java`: Demo que simula acciones de un editor y ejecuta operaciones de undo para mostrar el comportamiento LIFO.

Cómo compilar y ejecutar (Linux/zsh):

```bash
cd /home/brandon/Descargas/Trabajo_pilasEstructuras
javac Stack.java Main.java
java Main
```

Salida esperada (ejemplo):

La ejecución mostrará la pila de acciones, realizará varios `pop` (undos) y demostrará que las acciones se revierten en orden LIFO.

Notas y extensiones posibles:

- Añadir un stack de "redo": cuando haces undo, podrías almacenar la acción revertida en otra pila para permitir redo (también LIFO).
- Añadir serialización de acciones, manejo de transacciones o límites de tamaño de pila para producción.
