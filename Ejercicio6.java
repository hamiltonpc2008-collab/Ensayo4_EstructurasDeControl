/**
 *
 * @author PEÑA CONDOY
 */
public class Ejercicio6 {

    // Metodo que retorna un numero entre 1 y 100
    public static int obtenerNumero() {

        int numero = (int) (Math.random() * 100) + 1;

        return numero;
    }

    public static void main(String[] args) {

        // Llamada al metodo y almacenamiento del valor retornado
        int resultado = obtenerNumero();

        System.out.println("Numero obtenido: " + resultado);
    }
}