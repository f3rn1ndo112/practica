public static void main(String[] args) {
    ColaPasajeros cola = new ColaPasajeros();

    cola.encolar(new Pasajero("Juan", 123));
    cola.encolar(new Pasajero("Ana", 456));
    cola.encolar(new Pasajero("Luis", 789));

    cola.mostrar();

    System.out.println("\nBaja: " + cola.desencolar());
    
    cola.mostrar();

    Pasajero buscado = cola.buscar(456);
    if (buscado != null){
        System.out.println("\nEncontrado: " + buscado);
    }
    else{
        System.out.println("No se encontró el pasajero.");
    }
    
}
