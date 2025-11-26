public class ColaPasajeros {
    private Nodo frente;
    private Nodo fin;
    private int contador;
    private final int MAX = 10; // capacidad de la combi

    public ColaPasajeros() {
        frente = fin = null;
        contador = 0;
    }

    public boolean isEmpty() {
        return frente == null;
    }

    public boolean isFull() {
        return contador == MAX;
    }

    public void encolar(Pasajero p) {
        if (isFull()) {
            System.out.println("La combi está llena, no se pueden agregar más pasajeros.");
            return;
        }
        Nodo nuevo = new Nodo(p);
        if (isEmpty()) {
            frente = fin = nuevo;
        } else {
            fin.sig = nuevo;
            fin = nuevo;
        }
        contador++;
    }

    public Pasajero desencolar() {
        if (isEmpty()) {
            System.out.println("No hay pasajeros para bajar.");
            return null;
        }
        Pasajero aux = frente.dato;
        frente = frente.sig;
        contador--;
        if (frente == null)
            fin = null;
        return aux;
    }

    public void mostrar() {
        if (isEmpty()) {
            System.out.println("La combi está vacía.");
        }
        else {
            System.out.println("Primer Pasajero " + frente.dato);
        }
    }

    public Pasajero buscar(int dni) {
        Nodo aux = frente;
        while (aux != null) {
            if (aux.dato.getDni() == dni)
                return aux.dato;
            aux = aux.sig;
        }
        return null;
    }
}
