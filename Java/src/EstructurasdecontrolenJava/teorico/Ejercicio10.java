package EstructurasdecontrolenJava.teorico;

public class Ejercicio10 {
    public static void main(String[] args) {
        /*Ejercicio 10
        Realizar un programa que lea 4 números
        (comprendidos entre 1 y 20 ) e imprima el número ingresado seguido de tantos asteriscos como indique su valor. Por ejemplo:
            5 *****
            3 ***
            11 ***********
            2 **
            */
        for (int i = 0; i < 4; i++) {
            int numero = (int) (Math.random() * 20) + 1;
            String a = "";
            for (int j = 0; j < numero; j++) {
                a = a.concat("*");
            }
            System.out.println(numero +" "+ a);
        }

    }
}
