package EstructurasdecontrolenJava.teorico;

import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        /*Escriba un programa que valide si una nota está entre 0 y 10,
        sino está entre 0 y 10 la nota se pedirá de nuevo hasta que la nota sea correcta.
         */
        Scanner ingreso = new Scanner(System.in);
        int nota;
        do {

            System.out.println("ingrese norta entre 1 y 10");
            nota = ingreso.nextInt();
            if (nota >= 10 ){
                System.out.println("ingreso valor no valido");
            }else{
                break;
            }
        }while (nota >10 );
        ingreso.close();
    }
}
