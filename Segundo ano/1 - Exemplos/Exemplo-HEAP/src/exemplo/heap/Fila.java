package exemplo.heap;

import java.util.LinkedList;

public class Fila extends Object {

    LinkedList<Object> fila = new LinkedList();

    public void enfileirar(Object o) {
        fila.addLast(o);
    }

    public void desenfileirar() {
        fila.removeFirst();
    }

    public boolean estaVazia() {
        if (fila.size() == 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return "Fila = " + fila;
    }
}
