import java.util.Scanner;
import java.lang.Math;

public class App 
{
    public static void main(String[] args) throws Exception 
    {
        System.out.println("Bienvenido!");
        /*char letra = 'd';           /* Char se utiliza para cuando quieres usar un caracter y se usa ''. */
        /*String letras = "XD";       /* String se utiliza para una cadena de texto y con "". */
        /*System.out.println(letras);
        System.out.println(letra);
        /* En java para definir constantes se utiliza "final" */
        /*para referirse al and se utiliza && */
        /*para referirse al or se utiliza ||  */





        Scanner keyboard = new Scanner(System.in);      /*La función Scanner se encarga de escanear las teclas pulsadas. En este caso guardo como variable "Scanner" la variable "keyboard." */
        String input = keyboard.nextLine();             /*Esta línea indica que la próxima línea se dedicará a la entrada de texto que tendrá como valor la variable "input" */
        /*System.out.println(input);                      /*Esta línea imprime la variable que hemos creado, "input" */
        String linea = input;                           /*Aquí creamos una variable String llamada "linea" que almacena el dato del "input" */
        System.out.println(linea);                      /*La variable línea almacena la entrada de teclado de "input" */
    }
}