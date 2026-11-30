package arreglosymatrices;
import java.util.Scanner;
/**
 *
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[][] matriz = new int[4][4];
        int sumaDiagonal;
        sumaDiagonal = 0;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Ingrese un valor para [" + i + "][" + j + "]: ");
                matriz[i][j] = teclado.nextInt();
            }
        }
        System.out.println("Elementos de la diagonal principal:");
        for (int i = 0; i < matriz.length; i++) {
            System.out.println(matriz[i][i]);
            sumaDiagonal = sumaDiagonal + matriz[i][i];
        }
        System.out.println("Suma de la diagonal principal:" + sumaDiagonal);
        teclado.close();
    }
}