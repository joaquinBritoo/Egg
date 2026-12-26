package IntroducciónaJava.practico;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args){
       /*Escribir un programa que pida dos números enteros
        por teclado y calcule la suma de los dos. El programa deberá después mostrar el resultado de la suma*/
        int numero;
        int numero2;
        Scanner ingreso = new Scanner(System.in );
        System.out.println("ingrese un numero: " );
        numero = ingreso.nextInt();
        System.out.println("ingrese un numero: " );
        numero2 = ingreso.nextInt();
        int suma = numero + numero2;
        System.out.println("suma: "+suma );
        ingreso.close();
    }
}
