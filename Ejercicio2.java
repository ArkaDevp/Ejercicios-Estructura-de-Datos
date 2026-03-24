package escenario.tres;

import java.util.*;
import java.util.stream.Collectors;
/*
Desarrolle una solución que lea un arreglo de 10 números enteros e identifique el
segundo número más grande, La solución debe solicitar por consola el listado de los 10
números, la salida de este programa debe mostrar el 2 número más grande del arreglo.
 */

/*
Nombres:
Santiago Posada Garcia
Angelo Acevedo Cano
Santiago Garcia Castañeda
*/

public class Ejercicio2 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int[] arrayA = new int[10];

        for (int i = 0; i < arrayA.length; i++){
            arrayA[i] = leerEntero(sc, "Ingresa el valor del array en la posicion: " + i);
        }

        System.out.println("El segundo mayor es: " + segundoMayr(arrayA));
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
    Funcion que recibe un array de enteros
    Retorna el segundo mayor entero
    Convierte el array en una lista mediante un Stream, usa funciones Lambda como distinct para eliminar repetidos,
    boxed para convertirlas en su dato envoltorio. Se usa sort para organizar de forma inversa.

    Si al eliminar los repetidos, el tamaño del array es menor a 2, eso significa que todos los numeros son iguales,
    por lo que manda una excepcion donde indica que debe de tener al menos dos numeros distintos.
     */
    public static int segundoMayr(int[] arrayA){
        List<Integer> resultado = Arrays.stream(arrayA)
                .distinct()
                .boxed()
                .collect(Collectors.toList());
        resultado.sort(Collections.reverseOrder());
        if(resultado.size() < 2){
            throw new IllegalArgumentException("El arreglo debe de tener al menos dos numeros distintos");
        }
        return resultado.get(1);
    }
}
