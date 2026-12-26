package EstructurasdecontrolenJava.practico;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        /*Realizar un programa que solo
        permita introducir solo frases o
         palabras de 8 de largo.
         Si el usuario ingresa una frase o palabra de
          8 de largo se deberá de imprimir un mensaje por
           pantalla que diga “CORRECTO”, en caso contrario,
           se deberá imprimir “INCORRECTO”.
           Nota: investigar la función Lenght() en Java.
         */
        Scanner ingreso = new Scanner(System.in);
        System.out.println("ingrese frase: ");
        String frase = ingreso.nextLine();
        System.out.println(frase.length());
        if(frase.length() == 8){
            System.out.println("CORRECTO");
        }else{
            System.out.println("INCORRECTO");
        }
        ingreso.close();
    }
}
