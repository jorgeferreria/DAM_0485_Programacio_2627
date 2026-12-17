package pkg21_a01_metodes;

import java.util.Scanner;
import static pkg21_a01_metodes.UtilitatsEnters.*;

public class Main {

    public static void main(String[] args) {
        int opcio;
        boolean continuar = true;

        do {
            mostrarMenu();

            opcio = llegirOpcio();

            switch (opcio) {
                case 1:
                    System.out.println("Factorial: " + calcularFactorial(entrarEnterPositiu()));
                    break;
                case 2:
                    System.out.println(esCapicua(entrarEnterPositiu()));
                    break;
                case 3:
                    System.out.println("És Primer: " + esPrimer(entrarEnterPositiu()));
                    break;
                case 4:
                    System.out.println(comparar(entrarEnterPositiu(), entrarEnterPositiu()));
                    break;
                case 5:
                    System.out.println("Fins a la propera!");
                    continuar = false;
                    break;
                default:
                    System.out.println("Opció NO vàlida! Tria una opció del 1 al 5");
                    break;
            }

        } while (continuar);

    }

    public static int llegirOpcio() {
        Scanner sc = new Scanner(System.in);
        System.out.print("> ");
        while (!sc.hasNextInt()) {
            System.out.println("Error: has d'introduir un nombre enter.");
            sc.nextLine();
        }
        return sc.nextInt();
    }

    public static void mostrarMenu() {
        System.out.print("---- MENÚ ----\n"
                + "Tria una opció: \n"
                + "\t1. Factorial\n"
                + "\t2. Capicua\n"
                + "\t3. Es Primer\n"
                + "\t4. Comparar dos nombres\n"
                + "\t5. Salir\n");
    }

}
