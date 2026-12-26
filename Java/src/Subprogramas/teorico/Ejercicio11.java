package Subprogramas.teorico;

import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        System.out.println("ingrese caracteres: ");
        Scanner ingreso = new Scanner(System.in);
        String caracteres = ingreso.nextLine();
        System.out.println(codificador(caracteres));
        ingreso.close();

    }
    public static String codificador(String caracteres ){
        String resultado = "";

        for (int i = 0; i < caracteres.length(); i++) {
            char c = caracteres.charAt(i);
            resultado += switch (c) {
                case 'a', 'A' -> '@';
                case 'e', 'E' -> '#';
                case 'i', 'I' -> '$';
                case 'o', 'O' -> '%';
                case 'u', 'U' -> '*';
                default         -> c;
            };
        }

        return resultado;
    }
}
