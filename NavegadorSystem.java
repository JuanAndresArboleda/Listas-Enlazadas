package ListasEnlazadas.Escenario2;

public class NavegadorSystem {
    public static void main(String[] args) {
        ListaHistorial historial = new ListaHistorial();
        historial.agregar("google.com");
        historial.agregar("youtube.com");
        historial.agregar("github.com");
        
        historial.mostrar();
        historial.mostrarInverso();
        
        System.out.println("Buscando github: " + historial.buscar("github.com"));
        historial.eliminar("youtube.com");
        historial.mostrar();
    }
}