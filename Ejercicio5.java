/**
 *
 * @author PEÑA CONDOY
 */
public class Ejercicio5 {

    // Metodo que realiza las operaciones
    public static void operaciones(double a, double b) {

        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicacion: " + (a * b));
        System.out.println("Division: " + (a / b));
    }

    public static void main(String[] args) {

        // Llamada al metodo
        operaciones(20, 5);
    }
}