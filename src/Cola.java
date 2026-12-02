/**
 * Cola (FIFO) implementada con nodos enlazados.
 * El primer elemento en entrar es el primero en salir.
 */
public class Cola<T> {
    private Nodo<T> frente;   // por aquí SALEN los elementos
    private Nodo<T> fin;      // por aquí ENTRAN los elementos
    private int tamanio;

    public Cola() {
        frente = null;
        fin = null;
        tamanio = 0;
    }

    /** Agrega un elemento al final de la cola. Complejidad O(1). */
    public void encolar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (estaVacia()) {
            frente = nuevo;            // primer elemento: es frente y fin
        } else {
            fin.setSiguiente(nuevo);   // se forma detrás del último
        }
        fin = nuevo;
        tamanio++;
    }

    /** Saca y devuelve el elemento del frente. Complejidad O(1). */
    public T desencolar() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola esta vacia");
        }
        T dato = frente.getDato();
        frente = frente.getSiguiente();  // el segundo pasa a ser el frente
        if (frente == null) {
            fin = null;                  // la cola quedó vacía
        }
        tamanio--;
        return dato;
    }

    /** Devuelve el elemento del frente sin sacarlo. */
    public T verFrente() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola esta vacia");
        }
        return frente.getDato();
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int getTamanio() {
        return tamanio;
    }

    /** Recorre la cola del frente al fin sin modificarla. */
    public void mostrar(String sangria) {
        Nodo<T> actual = frente;
        int posicion = 1;
        while (actual != null) {
            System.out.println(sangria + posicion + ". " + actual.getDato());
            actual = actual.getSiguiente();
            posicion++;
        }
    }
}
