package escenario.tres;

import java.util.*;

/*
Desarrolle una solución que permita leer por consola un arreglo de Strings y que
retorne la cadena más larga ingresada por el usuario, la solución debe solicitar al usuario
el tamaño del arreglo y el ingreso de cada uno de los Strings, la salida de este programa
debe indicar el índice de donde se encuentra el String más largo y la palabra.
 */

/*
Nombres:
Santiago Posada Garcia
Angelo Acevedo Cano
Santiago Garcia Castañeda
*/

public class Ejercicio3 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        int tam = leerEnteroPositivo(sc, "Ingrese el tamaño del array: ");
        sc.nextLine();
        String[] array = new String[tam];

        for (int i = 0; i < array.length; i++) {
            System.out.println("Ingrese el string en la posicion: " + i + ":");
            array[i] = sc.nextLine();
        }

        stringMasLargo(array);
    }

    /*
    Funcion que recibe un objeto scanner y un mensaje para indicar que debe de ingresar el usuario
    Realiza una validacion que verifica tanto que el dato ingresado sea un Entero y que su dato sea un numero mayor que 0
     */
    public static int leerEnteroPositivo(Scanner sc, String mensaje){
        System.out.println(mensaje);
        if(!sc.hasNextInt() && sc.nextInt() <= 0){
            System.out.println("Error: Tienes que ingresar un numero entero Positivo");
            sc.next();
            System.out.println(mensaje);
        }
        return sc.nextInt();
    }

    /*
    Funcion que recibe un Array de Strings
    Ordena el array mediante un Stream, donde con distinct() elimina repetido y mediante sorted los ordena por su
    longitud de mayor a menor.

    Si el array ingresado no esta vacido o su tamaño es distinto de cero, procede a imprimir el String mas largo y su tamaño.
     */
    public static void stringMasLargo(String[] array){
        if(array == null || array.length == 0){
            System.out.println("El array esta vacio");
            return;
        }
        String[] arrayOrdenado = Arrays.stream(array)
                .distinct()
                .sorted(Comparator.comparingInt(String::length).reversed())
                .toArray(String[]::new);
        System.out.println("El string mas largo es: " + arrayOrdenado[0]);
        System.out.println("Su tamaño es de:" + arrayOrdenado[0].length());
    }
}
