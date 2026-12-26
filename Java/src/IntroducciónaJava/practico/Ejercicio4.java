package IntroducciónaJava.practico;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args){
        /*Dada una cantidad de grados centígrados se debe mostrar su equivalente en
        grados Fahrenheit. La fórmula correspondiente es: F = 32 + (9 * C / 5).
         */
        Scanner ingreso = new Scanner(System.in);
        double centigrados;
        System.out.println("ingrese centigrados: " );
        centigrados = ingreso.nextDouble();
        double Fahrenheit  = 32 + (9 * centigrados / 5);
        System.out.println("Fahrenheit " + Fahrenheit );
        ingreso.close();
    }
}
