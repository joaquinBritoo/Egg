package Subprogramas.practico;

public class ejercicio3 {
    public static void main(String[] args) {
        System.out.println("ingrese euros:");
        int n1 = ((int) (Math.random() * 100) + 1);
        dolares(n1);
        yenes(n1);
        libras(n1);
    }
    public static void dolares(int n1){
        System.out.println("conversion a dolar "+ n1*1.28611);
    }
    public static void yenes (int n1){
        System.out.println("conversion a libra: " + n1*0.86);
    }
    public static void libras(int n1){
        System.out.println("conversion a yenes: " + n1*129.852);
    }
}
