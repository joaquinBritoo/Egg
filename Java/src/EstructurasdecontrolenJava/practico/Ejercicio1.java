package EstructurasdecontrolenJava.practico;

public class Ejercicio1 {
    public static void main(String[] args) {
        /*Crear un programa que dado un número determine si es par o impar*/
        int numero = (int) (Math.random() * 20) + 1;
        System.out.println("numero "+ numero );
        if( numero % 2 == 0){
            System.out.println("par");
        }else{
            System.out.println("impar");

        }

    }
}
