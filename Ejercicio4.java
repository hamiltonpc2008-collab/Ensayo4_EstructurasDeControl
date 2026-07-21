/**
 *
 * @author PEÑA CONDOY
 */
public class Ejercicio4 {

    // Metodo que recibe el nombre y la edad
    public static void mostrarDatos(String nombre, int edad) {

        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);

        if (edad >= 18) {
            System.out.println("Es mayor de edad.");
        } else {
            System.out.println("Es menor de edad.");
        }
    }

    public static void main(String[] args) {

        // Llamada al metodo
        mostrarDatos("Carlos", 20);
    }
}