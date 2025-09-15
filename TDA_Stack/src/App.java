import java.util.Stack;

public class App {
    public static void main(String[] args) throws Exception {
        Stack<accions> acciones = new Stack<>();

        acciones.push(new accions(1,"Escribir titulo"));
        acciones.push(new accions(2,"Escribir parrafo"));
        acciones.push(new accions(3,"Borrar parrafo"));

        accions ultima = acciones.pop();
        System.out.println("Accion desecha: " + ultima);
        System.out.println("Siguiente en desechar: " + acciones.peek());
        System.out.println("Acciones restantes en la pila: ");

        for (accions a : acciones){
            System.out.println("-" + a);
        }
    }
}
class accions{
    int id;
    String accion;

    public accions(int id,String accion){
        this.id = id;
        this.accion = accion;
    }
    public String toString(){
        return "accion(id=" + id + ", accion=" + accion + ")";
    }
}
