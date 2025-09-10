import java.util.ArrayDeque;
import java.util.Deque;

public class App {
    public static void main(String[] args) {
        Deque historial = new ArrayDeque();

        historial.push("pagina1.com");
        historial.push("pagina2.com");
        historial.push("pagina3.com");

        System.out.println("historial actual:");
        for (Object pagina : historial) {
            System.out.println(pagina);
        }
        historial.pop();
        System.out.println("-------------------------");
        System.out.println("pagina actual:");
        System.out.println(historial.peek());

        historial.push("pagina4.com");
        System.out.println("-------------------------");
        System.out.println("historial final:");
        for (Object pagina : historial) {
            System.out.println(pagina);
        }
    }
}