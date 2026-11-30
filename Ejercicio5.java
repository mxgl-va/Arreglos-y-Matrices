package arreglosymatrices;
import java.util.Scanner;
/**
 *
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[12];
        int numero;
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese un número positivo: ");
            numero = teclado.nextInt();
            numeros[i] = numero + i;
        }
        System.out.println("Arreglo modificado:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }
        teclado.close();
    }
}