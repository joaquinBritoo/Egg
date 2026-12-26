package Subprogramas.practico;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner ingreso = new Scanner(System.in);
        String op;
        do {
            System.out.println("ingresas nombre de persona:");
            String nombre = ingreso.next();
            System.out.println("ingrese edad: ");
            esMayor(ingreso.nextInt());
            System.out.println("desea seguir ingresando personas? s/n");
            op = ingreso.next();
        }while (op.equals("s")) ;
    }
    public static void esMayor(int edad){

        if(edad>=18){
            System.out.println("es mayor");
        }else{
            System.out.println("es menor");
        }
    }
}
