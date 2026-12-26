package EstructurasdecontrolenJava.teorico;

import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        /*Implementar un programa que le pida dos números enteros al usuario y determine si ambos o alguno de ellos es mayor a 25.
         */
        Scanner ingreso = new Scanner(System.in);
        System.out.println("ingresar un numero: ");
        int numero1 = ingreso.nextInt();
        System.out.println("ingresar un numero: ");
        int numero2= ingreso.nextInt();
        if ((numero1 > 25 )&&(numero2> 25)  ){
            System.out.println("ambos numero son mayores a 25");
        } else if ((numero1 > 25 )|| (numero2> 25) ) {
            System.out.println("a menos uno es mayor");
        }else{
            System.out.println("ninguno es mayor");
        }
        ingreso.close();
    }
}
