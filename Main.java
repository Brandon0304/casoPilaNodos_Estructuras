public class Main {
    public static void main(String[] args) {
        Stack<String> undoStack = new Stack<>();

        // simulamos acciones del usuario
        undoStack.push("type: 'Hello'");
        undoStack.push("type: ' world'");
        undoStack.push("delete: 6 chars");
        undoStack.push("type: 'Java'");

        System.out.println("Pila de acciones (tope -> base):");
        System.out.println(undoStack);
        System.out.println();

        // hacemos dos 'undo'
        System.out.println("Realizando 1er undo: " + undoStack.pop());
        System.out.println("Estado de la pila: " + undoStack);

        System.out.println("Realizando 2do undo: " + undoStack.pop());
        System.out.println("Estado de la pila: " + undoStack);

        // peek el siguiente elemento a deshacer
        System.out.println("Próxima acción a deshacer (peek): " + undoStack.peek());
        System.out.println("Tamaño actual de la pila: " + undoStack.size());

        // vaciamos completamente con undo
        while (!undoStack.isEmpty()) {
            System.out.println("Undo: " + undoStack.pop());
        }

        System.out.println("Pila vacía: " + undoStack.isEmpty());
    }
}
