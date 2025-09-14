import java.util.ArrayDeque;
import java.util.Deque;

public class App {
    public static void main(String[] args) throws Exception {
        Deque<Accion> acciones = new ArrayDeque<>();

        acciones.push(new Accion(1, "Escribir título"));
        acciones.push(new Accion(2, "Escribir párrafo"));
        acciones.push(new Accion(3, "Borrar párrafo"));

        deshacerAccion(acciones);

        System.out.println("Lista de acciones:");
        for (Accion a : acciones) {
            System.out.println(a.nombre);
        }
    } 
    
    public static void deshacerAccion(Deque<Accion> acciones) {
            acciones.pop();
            System.out.println("Se deshizo la última acción.");
        
            System.out.println("La siguiente acción que se deshará: " + acciones.peek().nombre);
        }
}
