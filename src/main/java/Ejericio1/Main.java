package Ejericio1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Elija la opción correspondiente al tipo de figura a la cual quiera calcular su area" +
                "\n 1. Trianulo" +
                "\n 2. Rectangulo");

        Scanner teclado = new Scanner(System.in);
        int opcion = teclado.nextInt();
        teclado.nextLine();

        switch (opcion) {
            case 1:
                System.out.println("Ingrese el valor de la base del triangulo: ");
                double base = teclado.nextDouble();

                System.out.println("Ingrese el valor de la altura del triangulo: ");
                double altura = teclado.nextDouble();

                Triangulo t1 = new Triangulo(base, altura);
                t1.mostrarArea();
                break;
            case 2:
                System.out.println("Ingrese el valor de la base del rectangulo del rectangulo: ");
                double baseRectangulo = teclado.nextDouble();

                System.out.println("Ingrese el valor de la altura del rectangulo: ");
                double alturaRectangulo = teclado.nextDouble();

                Rectangulo r1 = new Rectangulo(baseRectangulo, alturaRectangulo);
                r1.mostrarArea();
                break;
            default:
                System.out.println("No se ha elegido ninguna opción, vuelva a intentarlo");
        }


    }
}
