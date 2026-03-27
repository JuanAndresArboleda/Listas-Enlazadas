package ListasEnlazadas.Escenario2;

class ListaHistorial {
    private NodoHistorial cabeza;
    private NodoHistorial cola;
    private int tamaño;

    public ListaHistorial() {
        this.cabeza = null;
        this.cola = null;
        this.tamaño = 0;
    }

    public void agregar(String url) {
        NodoHistorial nuevoNodo = new NodoHistorial(url);
        if (cabeza == null) {
            cabeza = nuevoNodo;
            cola = nuevoNodo;
        } else {
            cola.siguiente = nuevoNodo;
            nuevoNodo.anterior = cola;
            cola = nuevoNodo;
        }
        tamaño++;
    }

    public boolean eliminar(String url) {
        NodoHistorial actual = cabeza;
        while (actual != null) {
            if (actual.url.equals(url)) {
                if (actual.anterior != null) {
                    actual.anterior.siguiente = actual.siguiente;
                } else {
                    cabeza = actual.siguiente;
                }
                if (actual.siguiente != null) {
                    actual.siguiente.anterior = actual.anterior;
                } else {
                    cola = actual.anterior;
                }
                tamaño--;
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    public String buscar(String url) {
        NodoHistorial actual = cabeza;
        while (actual != null) {
            if (actual.url.equals(url)) {
                return "URL encontrada en historial.";
            }
            actual = actual.siguiente;
        }
        return "URL no encontrada.";
    }

    public void mostrar() {
        if (cabeza == null) {
            System.out.println("Historial vacío.");
            return;
        }
        System.out.println("--- Historial (Inicio -> Fin) ---");
        NodoHistorial actual = cabeza;
        while (actual != null) {
            System.out.println(actual.url);
            actual = actual.siguiente;
        }
        System.out.println("---------------------------------");
    }
    
    public void mostrarInverso() {
        if (cola == null) return;
        System.out.println("--- Historial (Fin -> Inicio) ---");
        NodoHistorial actual = cola;
        while (actual != null) {
            System.out.println(actual.url);
            actual = actual.anterior;
        }
        System.out.println("---------------------------------");
    }
}