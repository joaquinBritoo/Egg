package IntroducciónaJava.practico;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args){
        /*Escribir un programa que pida una frase y la muestre toda en mayúsculas y después toda en minúsculas.
         */
        String frase;
        Scanner ingreso = new Scanner(System.in);
        System.out.print("ingrese una frase: " );
        frase = ingreso.next();

        System.out.println("frase en minuscula: "+ (frase.toLowerCase()));
        System.out.println("frase en MAYUSCULAS: "+ (frase.toUpperCase()));
        ingreso.close();
    }
}
