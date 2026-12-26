package IntroducciónaJava.practico;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args){
        /*Escribir un programa que pida tu nombre, lo guarde en una variable y lo muestre por pantalla.*/
        Scanner ingreso = new Scanner(System.in );
        System.out.println("ingrese su nombre ");
        String nombre =ingreso.next();
        System.out.println(nombre);
        ingreso.close();
    }
}
