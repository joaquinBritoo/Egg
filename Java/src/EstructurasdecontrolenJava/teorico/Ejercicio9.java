package EstructurasdecontrolenJava.teorico;

import java.util.Scanner;
import  java.util.random.*;
public class Ejercicio9 {
    public static void main(String[] args) {
        /*Ejercicio 9
        Escriba un programa que lea 20 números.
         Si el número leído es igual a cero se debe salir del bucle y
         mostrar el mensaje "Se capturó el numero cero".  El programa deberá calcular y mostrar el resultado
         de la suma de los números leídos, pero si el número es negativo no debe sumarse. Nota: recordar el uso de la sentencia break
            */
        int suma = 0;

        for (int i = 1; i < 21; i++) {
            int numero = (int) (Math.random() * 201) - 100;
            System.out.println("Se ingreso el: "+ numero + " vueta nuemro: " + i);
            if (numero == 0){
                System.out.println("se capturo el cero");
                break;
            } else if (numero >= 1) {
                suma += numero;
            }
        }
        System.out.println("resultado suma = " + suma);

    }
}
