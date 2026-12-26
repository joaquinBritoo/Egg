package EstructurasdecontrolenJava.practico;

import java.util.Scanner;

public class Ejercio2 {
    public static void main(String[] args) {
        /*Crear un programa que pida una frase y si esa
        frase es igual a “eureka” el programa pondrá un mensaje
         de Correcto, sino mostrará un mensaje de Incorrecto.
          Nota: investigar la función equals() en Java.
         */
        Scanner ingreso = new Scanner(System.in);
        System.out.println("ingrese frase: ");
        String frase = ingreso.nextLine();
        if (frase.equals("eureka")){
            System.out.println("Correcto");
        }else{
            System.out.println("Incorrecto");
        }
        ingreso.close();
    }
}
