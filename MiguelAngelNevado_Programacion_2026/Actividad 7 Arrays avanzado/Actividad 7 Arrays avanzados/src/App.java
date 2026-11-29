import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;
public class App 
{
    static Random random = new Random();
    static Scanner keyboard = new Scanner(System.in);
    public static void main(String[] args) throws Exception 
    {
        //ejercicio1();
        //ejercicio2();
        //ejercicio3();
        ejercicio4();
    }

    // EJERCICIO 1
    // Crea un programa que genere un arreglo (vector) de tamaño N con (números
    // aleatorios que no se repitan entre sí). El rango de los números y el tamaño N los
    // puedes definir tú.
    // *Pista: Cuando generes un número, tendrás que comprobar si ya existe en el array
    // antes de añadirlo.*
    public static void ejercicio1()
    {
        int N = 10;
        int[] vector = new int[N];

        for (int i = 0; i < vector.length; i++)
        {
            vector[i] = random.nextInt(N) + 1;
            int j = 0;
            while (j < i)
            {
                if (vector[i] == vector[j])
                {
                    vector[i] = random.nextInt(N) + 1;
                    j = 0;
                }
                else
                {
                    j++;
                }
            }
        }
        System.out.println(Arrays.toString(vector));
    }

    // EJERCICIO 2
    // De una empresa de transporte se quiere guardar el nombre de los conductores que
    // tiene, y los kilómetros que conducen cada día de la semana.
    // Para guardar esta información, se van a utilizar dos arreglos:
    // * `nombre`: Un vector para guardar los nombres de los conductores.
    // * `kms`: Una tabla (matriz) para guardar los kilómetros que realizan cada día de
    // la semana (por ejemplo, 5 conductores y 7 días).
    // El programa debe generar un nuevo vector llamado `totalKms` con los kilómetros
    // totales que realiza cada conductor durante la semana. Al finalizar, se debe mostrar
    // una lista con los nombres de los conductores y, al lado, el total de kilómetros que
    // ha realizado cada uno.
    public static void ejercicio2()
    {
        String[] nombre = new String[5];
        int[][] kms = new int[nombre.length][7];
        int[] totalKms = new int[nombre.length];

        // ESTABLECER EL NOMBRE DEL CONDUCTOR
        for (int i = 0; i < nombre.length; i++)
        {
            System.out.println("Introduce el nombre del conductor " + (i+1));
            nombre[i] = keyboard.nextLine();
        }
        System.out.println(Arrays.toString(nombre));

        // ESTABLECER CUANTOS KILOMETROS HACEN A LA SEMANA
        for (int i = 0; i < nombre.length; i++)
        {
            System.out.println();
            for (int j = 0; j < nombre.length; j++)
            {
                System.out.println("Introduce cuantos kms " + nombre[i] + " hizo el día " + (j+1));
                kms[i][j] = keyboard.nextInt();
            }
        }

        // MOSTRAR LOS KMS DE CADA UNO
        for (int i = 0; i < kms.length; i++)
        {
            System.out.print(nombre[i] + "\t");
            for (int j = 0; j < kms[i].length; j++)
            {
                System.out.print(kms[i][j] + "\t");
            }
            System.out.println();
        }

        // CALCULAR TOTAL KMS
        for (int i = 0; i < kms.length; i++)
        {
            int aux = 0;
            for (int j = 0; j < kms[i].length; j++)
            {
                // El valor i = 1 de nombre equivale al i = 1 de total KMS, significando que:
                // Si marcos está en nombre[i], marcos es el totalKms[1]
                // En kms, marcos sería el nombre[i][j], siendo "i" el indicador de que es él,
                // y "j" el indicador de Kms que hace a la semana.
                aux = kms[i][j];
                totalKms[i] += aux;
            }
        }
        System.out.println();

        // MOSTRAR TOTAL DE KMS
        System.out.printf("\nEl total de KMs de cada camionero es: \n");
        for (int i = 0; i < nombre.length; i++)
        {
            System.out.print(nombre[i] + "\t" + totalKms[i] + " KMs");
            System.out.println();
        }
    }

    // EJERCICIO 3
    // Crea un programa que lea los precios de 5 artículos y las cantidades vendidas por
    // una empresa en sus 4 sucursales. El programa debe informar:
    //      -Las cantidades **totales de cada artículo** vendido (sumando todas las
    //       sucursales).
    //      -La cantidad total de artículos vendidos en la **sucursal 2**.
    //       La cantidad del **artículo 3** que se vendió en la **sucursal 1**.
    //      -La **recaudación total** de cada sucursal .
    //      -La **recaudación total** de la empresa (sumando todas las sucursales).
    //      -La sucursal de **mayor recaudación**.
    public static void ejercicio3()
    {
        double[] precios = new double[5];
        double[][] articulosPrecios = new double[precios.length][2];
        double[][] sucursales = new double[4][precios.length];
        double[][] totalProductos = new double[4][precios.length];
        double[][] totalSucursales = new double[1][precios.length];

        // CREAR TABLA CON LOS DOS PRECIOS
        for (int i = 0; i < precios.length; i++)
        {
            System.out.println("Indica el precio para el artículo nº " + (i+1));
            precios[i] = keyboard.nextDouble();
        }

        for (int i = 0; i < articulosPrecios.length; i++)
        {
            articulosPrecios[i][0] = (i+1);
            articulosPrecios[i][1] = precios[i];
        }

        // MOSTRAR COLUMNAS Y FILAS
        System.out.println("Producto \tPrecio");
        for (int i = 0; i < articulosPrecios.length; i++)
        {
            for (int j = 0; j < articulosPrecios[i].length; j++)
            {
                System.out.print(articulosPrecios[i][j] + "\t\t");
            }
            System.out.println();
        }

        // CREAR TABLA CON LA SUCURSAL
        for (int i = 0; i < sucursales.length; i++)
        {
            for (int j = 0; j < sucursales[i].length; j++)
            {
                // Las sucursales indican la cantidad de producto que han vendido
                double cantidadArticulo = 0;
                System.out.println("Cuanto ha vendido la sucursal nº " + (i+1) + " del producto " + (j+1));
                cantidadArticulo = keyboard.nextDouble();
                sucursales[i][j] = cantidadArticulo;
            }
        }

        // CALCULAR CANTIDAD TOTAL DE CADA ARTICULO VENDIDO POR SUCURSALES
        System.out.println(Arrays.deepToString(sucursales));
        for (int i = 0; i < sucursales.length; i++)
        {
            for (int j = 0; j < precios.length; j++)
            {
                double cantidad = sucursales[i][j];
                totalProductos[i][j] = cantidad*precios[j];
            }
        }

        // SUMAR TOTAL DE LAS SUCURSALES
        for (int i = 0; i < sucursales.length; i++)
        {
            for (int j = 0; j < sucursales[i].length; j++)
            {
                totalSucursales[0][j] += totalProductos[i][j];
            }
        }

        // Las cantidades totales de cada artículo vendido (sumando todas las sucursales).
        for (int i = 0; i < totalSucursales.length; i++)
        {
            for (int j = 0; j < totalSucursales[i].length; j++)
            {
                System.out.print(totalSucursales[i][j] + "\t\t");
            }
            System.out.println();
        }

        // La cantidad total de artículos vendidos en la **sucursal 2**.
        double totalSucursal2 = sucursales[1][0];
        for (int i = 0; i < sucursales.length; i++)
        {
             totalSucursal2 += sucursales[1][i];
        }
        System.out.println("En la sucursal 2 hay " + totalSucursal2 + " productos");
    }

    // EJERCICIO 4
    // Crear un programa de ordenador para gestionar los resultados de la **quiniela de
    // fútbol**. Para ello vamos a utilizar dos tablas (matrices) de 15 filas (una por
    // partido):
    //      - `equipos`: Una tabla de cadenas de texto de 15x2 donde se guarda el nombre del
    //          equipo local y el visitante de cada partido.
    //      - `resultados`: Una tabla de enteros de 15x2 donde se guardan los goles de cada
    //          equipo. La primera columna corresponde al equipo local y la segunda al visitante.
    // El programa irá pidiendo por teclado los nombres de los equipos de cada uno de los
    // 15 partidos y el resultado (goles del equipo 1 y goles del equipo 2). A
    // continuación, se imprimirá la quiniela completa de esa jornada de forma clara y
    // ordenada.
    public static void ejercicio4()
    {
        String[][] equipos = new String[2][15];
        int[][] resultados = new int[2][15]; // COLUMNA 0 = equipo local - COLUMNA 1 = equipo visitante
        for (int i = 0; i < 15; i++)
        {
            for  (int j = 0; j < equipos.length; j++)
            {
                System.out.println("Introduce el nombre del equipo " + (j+1) + " que jugó el partido " + (i+1));
                equipos[j][i] = keyboard.nextLine();
                System.out.println("Cuantos goles ha marcado el " + equipos[j][i] + " en el partido " + (i+1));
                resultados[j][i] = keyboard.nextInt();
                keyboard.nextLine();
            }
        }

        boolean vs = false;
        System.out.println();
        System.out.println("Partidos y equipos");
        for (int i = 0; i < equipos.length; i++)
        {
            for (int j = 0; j < equipos[i].length; j++)
            {
                System.out.print(equipos[i][j] + "\t\t");
            }
            System.out.println();
            if (!vs)
            {
                for (int e = 0; e < equipos[i].length;e++)
                {
                        System.out.print("VS" + "\t\t");
                }
            }
            System.out.println();
            vs = true;
        }
        
        System.out.println("Resultados de la quiniela");
        for (int i = 0; i < equipos.length; i++)
        {
            for (int j = 0; j < equipos[i].length; j++)
            {
                System.out.print(resultados[i][j] + "\t\t");
            }
            System.out.println();
        }

    }
}
 