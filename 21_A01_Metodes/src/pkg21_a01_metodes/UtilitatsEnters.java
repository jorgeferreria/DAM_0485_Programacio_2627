package pkg21_a01_metodes;

import java.util.Scanner;

public class UtilitatsEnters {

    public static int entrarEnterPositiu() {
        Scanner sc = new Scanner(System.in);
        int num = 0;
        boolean pendentValidar = true;

        while (pendentValidar) {
            System.out.print("Introduce un entero mayor que 0: ");
            if (!sc.hasNextInt()) {
                System.out.print("Dato incorrecto, introduce un entero: ");
            } else {
                num = sc.nextInt(); //es llegeix del buffer i s'assigna a num
                if (num > 0) {
                    pendentValidar = false;
                } else {
                    System.out.print("Dato incorrecto, introduce un positivo: ");
                }
            }
            sc.nextLine(); // neteja la resta de la línia (dada errònia i \n, o només \n)
        }

        return num;
    }

    public static long calcularFactorial(int num) {
        long factorial = 1L;

        // CALCULAR FACTORIAL
        for (int i = 2; i <= num; i++) {
            factorial *= i;
        }

        return factorial;
    }

    public static boolean esPrimer(int num) {
        boolean esPrimo = true;
        int index = 2;

        while (index < num / 2 && esPrimo) {
            if (num % index == 0) {
                esPrimo = false;
            }
            index++;
        }

        return esPrimo;
    }

    public static int comparar(int num1, int num2) {
        int valor;

        if (num1 > num2) {
            valor = 1;
        } else if (num1 < num2) {
            valor = -1;
        } else {
            valor = 0;
        }

        return valor;
    }

    public static boolean esCapicua(int num) {
        boolean capicua;
        int numTemporal = num, invers = 0;

        while (numTemporal > 0) {
            invers = invers * 10 + numTemporal % 10;
            numTemporal /= 10;
        }

        if (num == invers) {
            capicua = true;
        } else {
            capicua = false;
        }

        return capicua;
    }
}
