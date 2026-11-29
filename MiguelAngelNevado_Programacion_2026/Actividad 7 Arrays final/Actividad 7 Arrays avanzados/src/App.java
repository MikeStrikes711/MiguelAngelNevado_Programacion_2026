import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;
public class App 
{
    static Random random = new Random();
    static Scanner keyboard = new Scanner(System.in);
    public static void main(String[] args) throws Exception 
    {
        ejercicio1();
    }

    // EJERCICIO 1
    // Escribe un programa que genere al azar **20 números enteros** comprendidos entre 0
    // y 9. Estos números se deben introducir en una matriz de 4 filas por 5 columnas.
    // El reto es que la matriz final debe tener una fila y una columna más para almacenar
    // las sumas parciales.
    //      - La última columna guardará la suma de cada fila.
    //      - La última fila guardará la suma de cada columna.
    //      - La celda de la esquina inferior derecha almacenará la suma total de todos
    // los números.
    // > La fila y columna extra pueden estar presentes en la construcción de la matriz.
    public static void ejercicio1()
    {
        int[][] matriz = new int[5][6];
        for (int i = 0; i < 4; i++)
        {
            for (int j = 0; j < 5; j++)
            {
                int num = random.nextInt(10);
                // Genera un número aleatorio entre 0 y 9
                matriz[i][j] = num;
                // Acumulamos en la última columna de esta fila (suma de la fila)
                matriz[i][5] += num;  
                // Acumulamos en la última fila de esta columna (suma de la columna)
                matriz[4][j] += num;  
                // Acumulamos en la esquina inferior derecha (suma total)
                matriz[4][5] += num;
            }
        } 

        for (int i = 0; i < 5; i++)
        {
            for (int j = 0; j < 6; j++)
            {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
 