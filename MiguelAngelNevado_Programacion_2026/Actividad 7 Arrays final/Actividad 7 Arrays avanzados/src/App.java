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
        //ejercicio2();
        //ejercicio3();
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
        for (int i = 0; i < matriz.length-1; i++)
        {
            for (int j = 0; j < matriz[i].length-1; j++)
            {
                int num = random.nextInt(10);
                // Genera un número aleatorio entre 0 y 9
                matriz[i][j] = num;
                // Acumulamos en la última columna de esta fila (suma de la fila)
                matriz[i][matriz[i].length-1] += num;  
                // Acumulamos en la última fila de esta columna (suma de la columna)
                matriz[matriz.length-1][j] += num;  
                // Acumulamos en la esquina inferior derecha (suma total)
                matriz[matriz.length-1][matriz[i].length-1] += num;
            }
        } 

        for (int i = 0; i < matriz.length; i++)
        {
            for (int j = 0; j < matriz[i].length; j++)
            {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // EJERCICIO 2
    // Crea un programa que haga lo siguiente:
    //  1. Pide al usuario un tamaño para un array de números.                              [HECHO]
    //  2. Rellena el array con números aleatorios entre 1 y 300.                           [HECHO]
    //  3. Pide al usuario que introduzca un **dígito** (de 0 a 9).                         [HECHO]
    //  4. Busca en el array todos los números que **acaben en ese dígito**
    //     y guárdalos en un nuevo array.                                                   [HECHO]
    //  5. Finalmente, muestra el array con los números encontrados.
    //     Por ejemplo, si el usuario elige el dígito `5`, el programa
    //     podría encontrar números como `25`, `155`, `85`, etc.                            [HECHO]
    public static void ejercicio2()
    {
        System.out.println("Introduce el tamaño del array que vamos crear");
        int tamano = keyboard.nextInt();
        int[] array = new int[tamano];
        int[] array2 = new int[0];
        for (int i = 0; i < array.length; i++)
        {
            array[i] = random.nextInt(300)+1;
        }
        System.out.println("Introduce un número del 0-9");
        int numero = keyboard.nextInt();
        if (numero > 9 || numero < 0)
        {
            System.out.println("Número no válido");
        }
        else
        {
            int aux = 0;
            // Busca en el array todos los números que acaben en ese dígito.
            for (int i = 0; i < array.length; i++)
            {
                if (array[i]%10 == numero)
                {
                    array2 = Arrays.copyOf(array2, array2.length+1);
                    array2[aux] = array[i];
                    aux++;
                }
            }
        }

        System.out.println(Arrays.toString(array));
        System.out.println(Arrays.toString(array2));
    }

    // EJERCICIO 3
    // Crea un array de 20 elementos, inicialmente vacío. El programa pedirá al usuario
    // que introduzca números por teclado. La mecánica es la siguiente:
    //      * Cada nuevo número introducido se colocará en la **posición 0** del array.
    //      * Esto obliga a que todos los elementos que ya estaban en el array se **desplacen
    //        una posición a la derecha**.
    // Cuando el usuario introduzca el número `0`, el programa finalizará y mostrará el
    // contenido útil del array (todos los números que se han introducido).
    // **Ejemplo de ejecución:**
    //      0. Estado inicial: Array vacío `[0, 0, 0, 0, 0, 0, 0, 0, 0, 0]`
    //      1. Introduces `5` -> Array: `[5, 0, 0, 0, 0, 0, 0, 0, 0, 0]`
    //      2. Introduces `12` -> Array: `[12, 5, 0, 0, 0, 0, 0, 0, 0, 0]` (el 5 se desplaza a
    //         la derecha)
    //      3. Introduces `8` -> Array: `[8, 12, 5, 0, 0, 0, 0, 0, 0, 0]` (el 12 y el 5 se
    //         desplazan)
    //      4. Introduces `0` -> Fin. El programa muestra: `[8, 12, 5, 0, 0, 0, 0, 0, 0, 0]`
    public static void ejercicio3()
    {
        int[] array = new int[20];
        int contador = 0;
        for (int i = 0; i < array.length; i++)
        {
            int numero = keyboard.nextInt();
            for (int j = contador; j > 0; j--)
            {
                array[j] = array[j - 1];
            }
            array[0] = numero;
            contador++;
            System.out.println(Arrays.toString(array));
        }
    }
}
 