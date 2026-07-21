/**
 *
 * @author PEÑA CONDOY
 */
public class Ejercicio2 {

    // Metodo para mostrar los numeros pares
    public static void mostrarPares() {

        for (int numero = 2; numero <= 100; numero += 2) {
            System.out.println(numero);
        }
    }

    public static void main(String[] args) {

        // Llamada al metodo
        mostrarPares();
    }
}