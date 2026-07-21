/**
 *
 * @author PEÑA CONDOY
 */
public class Ejercicio10 {

    // Metodo que retorna el mayor de dos numeros
    public static int mayor(int a, int b) {

        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {

        // Llamada al metodo y almacenamiento del resultado
        int resultado = mayor(15, 8);

        // Mostrar el mayor
        System.out.println("El numero mayor es: " + resultado);
    }
}