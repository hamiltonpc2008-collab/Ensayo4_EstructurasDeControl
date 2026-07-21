/**
 *
 * @author PEÑA CONDOY
 */
public class Ejercicio8 {

    // Metodo que calcula y retorna el area
    public static double calcularArea(double base, double altura) {

        double area = base * altura;

        return area;
    }

    public static void main(String[] args) {

        // Llamada al metodo y almacenamiento del resultado
        double resultado = calcularArea(10, 5);

        // Mostrar el resultado
        System.out.println("Area: " + resultado);
    }
}