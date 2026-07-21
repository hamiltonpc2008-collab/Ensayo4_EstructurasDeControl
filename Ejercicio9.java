/**
 *
 * @author PEÑA CONDOY
 */
public class Ejercicio9 {

    // Metodo que calcula y retorna el promedio
    public static double calcularPromedio(double n1, double n2, double n3) {

        double promedio = (n1 + n2 + n3) / 3;

        return promedio;
    }

    public static void main(String[] args) {

        // Llamada al metodo y almacenamiento del resultado
        double promedio = calcularPromedio(8, 7, 9);

        // Mostrar el promedio
        System.out.println("Promedio: " + promedio);

        // Verificar si aprobo
        if (promedio >= 7) {
            System.out.println("El estudiante aprobo.");
        } else {
            System.out.println("El estudiante no aprobo.");
        }
    }
}