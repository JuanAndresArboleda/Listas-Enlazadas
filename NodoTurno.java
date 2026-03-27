package ListasEnlazadas.Escenario1;

class NodoTurno {
    int numeroTurno;
    String nombreCliente;
    NodoTurno siguiente;

    public NodoTurno(int numeroTurno, String nombreCliente) {
        this.numeroTurno = numeroTurno;
        this.nombreCliente = nombreCliente;
        this.siguiente = null;
    }
}
