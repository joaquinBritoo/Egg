package Subprogramas.practico;

public class Ejercicio1 {
    public static void main(String[] args) {
        int n1 = ((int) (Math.random() * 100) + 1);
        int n2 = ((int) (Math.random() * 100) + 1);
        System.out.println("numero: "+n1 +" y "+n2);
        System.out.println("sumar: "+ sumar(n1,n2) );
        System.out.println("restar: "+ restar(n1,n2));
        System.out.println("multiplicar: "+ multiplicar(n1,n2));
        System.out.println("dividir: "+ dividir(n1,n2));

    }
    public static double sumar(int n1,int n2){

        return n1+n2;
    }
    public static double restar(int n1,int n2){

        return n1-n2;
    }
    public static double multiplicar (int n1,int n2){

        return n1*n2;
    }
    public static double dividir(int n1,int n2){

        return n1/n2;
    }

}
