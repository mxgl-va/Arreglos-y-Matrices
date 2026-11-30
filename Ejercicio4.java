package arreglosymatrices;
import java.util.Scanner;
/**
 *
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[20];
        int pares, impares, sumaPares, sumaImpares;
        pares = 0;
        impares = 0;
        sumaPares = 0;
        sumaImpares = 0;
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese un número entero: ");
            numeros[i] = teclado.nextInt();
            if (numeros[i] % 2 == 0) {
                pares++;
                sumaPares = sumaPares + numeros[i];
            } else {
                impares++;
                sumaImpares = sumaImpares + numeros[i];
            }
        }
        System.out.println("Cantidad de números pares: " + pares);
        System.out.println("Cantidad de números impares: " + impares);
        System.out.println("Suma de los pares: " + sumaPares);
        System.out.println("Suma de los impares: " + sumaImpares);
        teclado.close();
    }
}