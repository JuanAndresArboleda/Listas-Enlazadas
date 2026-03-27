package ListasEnlazadas.Escenario1;

public class PanaderiaSystem {
    public static void main(String[] args) {
        ListaTurnos fila = new ListaTurnos();
        fila.agregar(1, "Juan");
        fila.agregar(2, "Maria");
        fila.agregar(3, "Pedro");
        
        fila.mostrar();
        
        System.out.println("Atendiendo: " + fila.eliminar());
        System.out.println("Buscando turno 3: " + fila.buscar(3));
        
        fila.mostrar();
    }
}