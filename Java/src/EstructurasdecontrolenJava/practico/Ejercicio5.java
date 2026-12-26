package EstructurasdecontrolenJava.practico;

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        /*Escriba un programa en el cual se ingrese un valor límite positivo,
         y a continuación solicite números al usuario hasta
         que la suma de los números introducidos supere el límite inicial.
         */
        int suma = 0;
        int límite = (int) (Math.random() * 100) + 1;
        System.out.println("limite " + límite );
        do {
            int numero = (int) (Math.random() * 100) + 1;
            System.out.println("numero inrgesado " + numero);
            suma +=numero;
        }while (límite >suma);
        System.out.println("suma: " + suma);
    }
}
