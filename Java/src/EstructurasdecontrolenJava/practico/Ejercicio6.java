package EstructurasdecontrolenJava.practico;

public class Ejercicio6 {
    /*Realizar un programa que pida dos números enteros positivos
    por teclado y muestre por pantalla el siguiente menú:El usuario deberá
    elegir una opción y el programa deberá mostrar el resultado por pantalla
     y luego volver al menú. El programa deberá ejecutarse hasta que se
     elija la opción 5.
     Tener en cuenta que,
     si el usuario selecciona la opción 5,
     en vez de salir del programa directamente,
     se debe mostrar el siguiente mensaje de confirmación:
      ¿Está seguro que desea salir del programa (S/N)? Si el
      usuario selecciona el carácter ‘S’ se sale del programa,
      caso contrario se vuelve a mostrar el menú.
     */
    public static void main(String[] args) {
        boolean bandera = true;
        do {
            int n1 = (int) (Math.random() * 100) + 1;
            int n2 = (int) (Math.random() * 100) + 1;
            System.out.println("se ingreso el numero: "+ n1 +" y el numero: "+ n2);
            System.out.println("MENU\n 1.Sumar\n 2.Resta \n 3.Multiplicar \n " +
                    "4.Dividir\n 5.Salir\n Elegir opcion: \n");
            int op = (int) (Math.random() * 5) + 1;
            System.out.println("Se selecciono la opcion " + op);
            switch (op){
                case 1:
                    System.out.println("suma: "+(n1+n2));
                    break;
                case 2:
                    System.out.println("resta: "+ (n1-n2));
                    break;
                case 3:
                    System.out.println("multiplicacion: "+(n1*n2));
                    break;
                case 4:
                    System.out.println("dividir: "+ (n1/n2));
                    break;
                case 5 :
                    System.out.println("desea salir S/N");
                    int op2 = (int) (Math.random() * 2) + 1;
                    if (op2==1){
                        System.out.println("se eligio S");
                        bandera = false;
                    }else{
                        System.out.println("se eligio N");
                    }
            }

        }while (bandera);

    }
}
