/**
 *
 * @author PEÑA CONDOY
 */
public class Ejercicio11 {

    // Metodo que verifica si un numero es par
    public static boolean esPar(int numero) {

        return numero % 2 == 0;
    }

    public static void main(String[] args) {

        // Llamada al metodo
        boolean resultado = esPar(8);

        // Mostrar mensaje dependiendo del resultado
        if (resultado) {
            System.out.println("El numero es par.");
        } else {
            System.out.println("El numero es impar.");
        }
    }
}