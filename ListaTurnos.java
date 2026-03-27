package ListasEnlazadas.Escenario1;

class ListaTurnos {
    private NodoTurno cabeza;
    private NodoTurno cola;
    private int tamaño;

    public ListaTurnos() {
        this.cabeza = null;
        this.cola = null;
        this.tamaño = 0;
    }

    public void agregar(int turno, String nombre) {
        NodoTurno nuevoNodo = new NodoTurno(turno, nombre);
        if (cabeza == null) {
            cabeza = nuevoNodo;
            cola = nuevoNodo;
        } else {
            cola.siguiente = nuevoNodo;
            cola = nuevoNodo;
        }
        tamaño++;
    }

    public String eliminar() {
        if (cabeza == null) {
            return "No hay clientes en espera.";
        }
        String atendido = "Turno " + cabeza.numeroTurno + ": " + cabeza.nombreCliente;
        cabeza = cabeza.siguiente;
        if (cabeza == null) {
            cola = null;
        }
        tamaño--;
        return atendido;
    }

    public String buscar(int numeroTurno) {
        NodoTurno actual = cabeza;
        while (actual != null) {
            if (actual.numeroTurno == numeroTurno) {
                return "Encontrado: " + actual.nombreCliente;
            }
            actual = actual.siguiente;
        }
        return "Turno no encontrado.";
    }

    public void mostrar() {
        if (cabeza == null) {
            System.out.println("La fila está vacía.");
            return;
        }
        NodoTurno actual = cabeza;
        System.out.println("--- Lista de Espera ---");
        while (actual != null) {
            System.out.println("Turno " + actual.numeroTurno + " - " + actual.nombreCliente);
            actual = actual.siguiente;
        }
        System.out.println("-----------------------");
    }
    
    public int getTamaño() {
        return tamaño;
    }
}
