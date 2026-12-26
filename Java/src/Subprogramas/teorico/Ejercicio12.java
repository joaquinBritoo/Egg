package Subprogramas.teorico;

public class Ejercicio12 {
    public static void main(String[] args) {
        int numero1 = ((int) (Math.random() * 100) + 1);
        int numero2 = ((int) (Math.random() * 100) + 1);
        System.out.println("numero 1: " + numero1 + " numero 2: "+ numero2);
        esMultiplo(numero1,numero2);
    }
    public static void esMultiplo(int numero1, int numero2){
        if ( numero1 % numero2 == 0) {
            System.out.println("es muliplo");
        }else{
            System.out.println("no es multiplo");
        }
    }
}
