package arreglosymatrices;
import java.util.Scanner;
/**
 *
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double[] numeros = new double[10];
        double suma;
        double promedio;
        suma = 0;
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese un número real:");
            numeros[i] = teclado.nextDouble();
            suma = suma + numeros[i];
        }
        promedio = suma / numeros.length;
        System.out.println("Suma total:" + suma);
        System.out.println("Promedio:" + promedio);
        teclado.close();
    }
}