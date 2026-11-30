package arreglosymatrices;
import java.util.Scanner;
/**
 *
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[][] matriz = new int[4][4];
        int suma;
        suma = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Ingrese un valor para [" + i + "][" + j + "]: ");
                matriz[i][j] = teclado.nextInt();
                suma = suma + matriz[i][j];
            }
        }
        System.out.println("Suma total de los elementos: " + suma);
        teclado.close();
    }
}