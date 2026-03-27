package ListasEnlazadas.Escenario2;

class NodoHistorial {
    String url;
    NodoHistorial siguiente;
    NodoHistorial anterior;

    public NodoHistorial(String url) {
        this.url = url;
        this.siguiente = null;
        this.anterior = null;
    }
}
