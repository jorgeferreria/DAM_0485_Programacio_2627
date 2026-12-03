package pkg13_a00_arrays0;

import java.util.Scanner;

public class Act1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] edats = new int[10];
        int edat;
        boolean pendentValidar = true;

        for (int i = 0; i < edats.length; i++) {

            System.out.print("Introduce una edad válida (1-149): ");
            while (pendentValidar) {
                if (!sc.hasNextInt()) {
                    System.out.println("Dato incorrecto, introduce una edad válida");
                } else {
                    edat = sc.nextInt(); //es llegeix del buffer i s'assigna a num
                    if (edat > 0 && edat < 150) {
                        edats[i] = edat;
                        pendentValidar = false;
                    } else {
                        System.out.println("Dato incorrecto, introduce una edad entre 1 y 149: ");
                    }
                }
                sc.nextLine(); // neteja la resta de la línia (dada errònia i \n, o només \n)
            }
            pendentValidar = true;
        }

        for (int i = 0; i < edats.length; i++) {
            System.out.println(edats[i]);
        }
        
    }

}
