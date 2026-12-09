package pkg13_a00_arrays0;

import java.util.Scanner;

/*
* EXERCICI 1
* Objectius:
*   - Declarar i crear l'array sense inicialitzar-lo
*   - Recorregut de les dades d'un array
*   - Array totalment ocupat
*
* Demanar introduir les edats de 10 actors i emmagatzemar-les en un array
* de tipus int anomenat edats.
* En acabat, s'han d'imprimir totes les edats introduïdes en un format adient.
*/

public class Act01 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // DECLARAR I CREAR L'ARRAY SENSE INICIALITZAR-LO
        // Reservem espai per a 10 enters. Encara no hi posem cap valor:
        // Java omple automàticament totes les posicions amb 0.
        // Les posicions van de la 0 a la 9 (10 posicions en total).
        int[] edats = new int[10];

        // Variable auxiliar on guardem l'edat llegida ABANS de saber si és vàlida.
        // Només la copiarem a l'array quan haja passat la validació.
        int edat;

        // Bandera (boolean) que controla el bucle de validació:
        // true  -> encara no tenim una edat vàlida, cal tornar a demanar-la
        // false -> ja tenim una edat vàlida, podem passar a la següent posició
        boolean pendentValidar = true;

        // OMPLIR L'ARRAY (array totalment ocupat)
        // Recorrem totes les posicions, des de la 0 fins a edats.length - 1.
        // Fem servir edats.length (que val 10) en lloc d'escriure 10 a mà:
        // si algun dia canviem la mida de l'array, el bucle continuarà funcionant.
        // En acabar aquest for, les 10 posicions estaran plenes: array totalment ocupat.
        for (int i = 0; i < edats.length; i++) {

            System.out.print("Introdueix una edat vàlida (1-149): ");

            // BUCLE DE VALIDACIÓ: es repeteix fins que l'usuari introdueix una edat correcta.
            // Mentre no siga vàlida, NO avancem de posició (la i no canvia).
            while (pendentValidar) {

                // 1a comprovació: el que ha escrit l'usuari, és un número enter?
                // hasNextInt() només MIRA el buffer, no llegeix res.
                if (!sc.hasNextInt()) {
                    // No és un enter (per exemple "hola" o "2.5"): avisem l'usuari.
                    System.out.println("Dada incorrecta, introdueix una edat vàlida");
                } else {
                    // Sí que és un enter: ara sí que el llegim.
                    edat = sc.nextInt(); // es llegeix del buffer i s'assigna a edat

                    // 2a comprovació: l'enter està dins del rang acceptat (1-149)?
                    if (edat > 0 && edat < 150) {
                        // Edat correcta: la guardem a la posició i de l'array.
                        edats[i] = edat;
                        // Posem la bandera a false per sortir del while.
                        pendentValidar = false;
                    } else {
                        // És un enter però fora de rang (0, negatiu, 200...): avisem.
                        System.out.println("Dada incorrecta, introdueix una edat entre 1 i 149: ");
                    }
                }
                sc.nextLine(); // neteja la resta de la línia (dada errònia i \n, o només \n)
            }

            // MOLT IMPORTANT: tornem a posar la bandera a true.
            // Si no ho férem, a la següent volta del for la bandera seguiria a false,
            // no entraríem al while i NO es demanaria cap edat més
            // (les posicions restants es quedarien amb el valor 0).
            pendentValidar = true;
        }

        // RECORREGUT DE L'ARRAY PER MOSTRAR LES DADES
        // Tornem a recórrer totes les posicions (de 0 a edats.length - 1)
        // i imprimim el valor guardat a cadascuna.
        // edats[i] vol dir "el valor que hi ha a la posició i de l'array edats".
        //
        // Atenció a la diferència entre POSICIÓ i NÚMERO D'ACTOR:
        //   - Les posicions de l'array comencen per 0 (0, 1, 2... 9).
        //   - Les persones comptem a partir de 1 (actor 1, actor 2... actor 10).
        // Per això mostrem (i + 1) com a número d'actor, però llegim edats[i].
        System.out.println("\n* Edats dels actors *");
        for (int i = 0; i < edats.length; i++) {
            System.out.println("Actor " + (i + 1) + ": " + edats[i] + " anys");
        }
        
    }

}
