package escenario.tres;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
Desarrolle una solución que permita leer por consola 2 arreglos a=[], b=[] de números
enteros y retorne la intersección de estos dos arreglos. La solución debe solicitar por
consola el tamaño de ambos arreglos y debe permitir el ingreso de los valores para cada
uno de ellos; la salida de este programa deberá mostrar la intersección de los 2 arreglos,
si no existe intersección el programa debe indicarlo, tenga en cuenta que se debe validar
los valores ingresados por el usuario.
 */

/*
Nombres:
Santiago Posada Garcia
Angelo Acevedo Cano
Santiago Garcia Castañeda
*/

public class Ejercicio1 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int tamA = leerEnteroPositivo(sc, "Ingrese el tamaño del array A:");

        int[] arrayA = new int[tamA];

        for(int i = 0; i < tamA; i++){
            arrayA[i] = leerEntero(sc, "Ingresa el valor del array A en la posicion: " + i);
        }

        int tamB = leerEnteroPositivo(sc, "Ingrese el tamaño del array B");

        int[] arrayB = new int[tamB];

        for(int i = 0; i < tamB; i++){
            arrayB[i] = leerEntero(sc, "Ingresa el valor del array B en la posicion: " + i);
        }

        List<Integer> interseccion = obtenerInterseccion(arrayA, arrayB);

        if(interseccion.isEmpty()){
            System.out.println("No hay interseccion");
        }else{
            System.out.println("El conjunto de la interseccion entre A y B es: " + interseccion);
        }
    }

    /*
    Funcion que recibe un objeto scanner y un mensaje para indicar que debe de ingresar el usuario
    Llama a la funcion leerEntero, y añade una funcionalidad para verificar que el dato sea mayor que 0
    Funciona para indicar el tamaño de los Arrays

     */
    public static int leerEnteroPositivo(Scanner sc, String mensaje){
        int n;
        do{
            n = leerEntero(sc, mensaje);
            if(n <= 0){
                System.out.println("Error: Tienes que ingresar un numero mayor que 0");
            }
        }while(n <= 0);

        return n;
    }

    /*
    Funcion que recibe un objeto scanner y un mensaje para indicar que debe de ingresar el usuario
    Verifica que lo ingresado por el usuario sea un entero, funciona para guardar los datos para los Arrays de Enteros
     */
    public static int leerEntero(Scanner sc, String mensaje){
        System.out.println(mensaje);
        while(!sc.hasNextInt()){
            System.out.println("Error: Tienes que ingresar un numero entero");
            sc.next();
            System.out.println(mensaje);
        }
        return sc.nextInt();
    }

    /*
    Funcion que recibe dos arrays de enteros que retorna una Lista de enteros con la interseccion de los dos arrays
    Si no hay interseccion retorna una lista vacia
     */
    public static List<Integer> obtenerInterseccion(int[] arrayA, int[] arrayB){
        List<Integer> resultado = new ArrayList<>();
        for(int i = 0; i < arrayA.length; i++){
            for(int j = 0; j < arrayB.length; j++){
                if(arrayA[i] == arrayB[j]){
                    if (!resultado.contains(arrayA[i])){
                        resultado.add(arrayA[i]);
                    }
                }
            }
        }
        return resultado;
    }
}
