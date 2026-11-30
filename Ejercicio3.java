package arreglosymatrices;
import java.util.Scanner;
/**
 *
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[15];
        int mayor, menor, posicionMayor, posicionMenor;
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese un número entero: ");
            numeros[i] = teclado.nextInt();
        }
        mayor = numeros[0];
        menor = numeros[0];
        posicionMayor = 0;
        posicionMenor = 0;
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
                posicionMayor = i;
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
                posicionMenor = i;
            }
        }
        System.out.println("Número mayor:" + mayor);
        System.out.println("Número menor:" + menor);
        System.out.println("Posición del mayor:" + posicionMayor);
        System.out.println("Posición del menor:" + posicionMenor);
        teclado.close();
    }
}