public class ListaDoble {
    private int[] datos;          // almacena los valores
    private int[] siguiente;      // almacena el índice del siguiente nodo
    private int[] anterior;       // almacena el índice del nodo anterior
    private int inicio;           // índice del primer elemento
    private int fin;              // índice del último elemento
    private int libre;            // índice del próximo espacio libre
    private int capacidad;        // tamaño máximo de la lista

    public ListaDoble(int capacidad) {
        this.capacidad = capacidad;
        datos = new int[capacidad];
        siguiente = new int[capacidad];
        anterior = new int[capacidad];
        inicio = -1;
        fin = -1;
        libre = 0;

        for(int i = 0; i < capacidad; i++) { //inicialización de siguiente y anterior en -1
            siguiente[i] = -1;
            anterior[i] = -1;
        }
    }

    public void agregar(int valor) {
        if (capacidad == 0) { // verificar si la lista tiene espacio disponible 
            System.out.println("La lista esta llena, no se pueden agregar más elementos.");
            return;   
        }
        datos[libre] = valor; // se guarda el valor en el arreglo datos en posicion libre

        if (inicio == -1) { // si la lista esta vacía , el nuevo nodo se convierte en inicio y fin
            inicio = libre;
            fin = libre;
            siguiente[libre] = -1;
            anterior[libre] = -1; // como no tiene anterior ni siguiente se marcan como -1
        } else { // si la lista no esta vacía se enlaza al nodo anterior (fin) y se actualiza el puntero
            anterior[libre] = fin;
            siguiente[fin] = libre;
            siguiente[libre] = -1; // el nuevo es el ultimo
            fin = libre;
        }

        libre++;
        
    }

    public void eliminar(int posicion) {
        
    }



}
