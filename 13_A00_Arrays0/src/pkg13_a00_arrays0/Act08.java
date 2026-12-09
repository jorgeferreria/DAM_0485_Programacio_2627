package pkg13_a00_arrays0;

import java.util.Scanner;

/*
 * EXERCICI 8
 * Objectius:
 *   - Cerca en un array: Recorregut parcial
 *
 * Partint del programa realitzat a l'exercici 1, afegiu-li la següent funcionalitat:
 * S'ha de demanar a l'usuari que introdueixi una edat i s'ha de comprovar
 * si aquesta edat és a l'array. Mostrar la resposta adequada.
 */
public class Act08 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Array de 10 enters, creat sense inicialitzar (Java posa 0 a totes les posicions).
        int edats[] = new int[10];

        // edat  -> on guardem l'edat llegida (primer les 10 edats, després l'edat a buscar)
        // index -> posició de l'array que estem mirant durant la CERCA
        int edat = 0, index = 0;

        // continuar -> bandera dels bucles (validació i cerca)
        // trobat    -> resultat de la cerca: comença a false perquè,
        //              mentre no la trobem, suposem que l'edat NO hi és.
        boolean continuar = true, trobat = false;

        // 1) OMPLIR L'ARRAY (igual que a l'exercici 1)
        // La i indica la posició que estem omplint.
        // La i NO avança fins que el do-while acaba, és a dir, fins que l'edat és vàlida.
        for (int i = 0; i < edats.length; i++) {
            do {
                System.out.print("Dis-me l'edat " + (i + 1) + ": ");
                if (sc.hasNextInt()) {
                    edat = sc.nextInt();
                    if (edat > 0 && edat < 150) {
                        edats[i] = edat;
                        continuar = false; // edat correcta -> eixim del do-while
                    } else {
                        System.out.println("Error. Introdueix un nombre entre 1 i 149! ");
                    }
                } else {
                    System.out.println("Error. Introdueix un enter! ");
                }
                sc.nextLine(); // neteja el buffer
            } while (continuar);

            // Tornem a posar la bandera a true per a la següent edat.
            continuar = true;
        }

        // 2) DEMANAR L'EDAT A BUSCAR (amb la mateixa validació)
        // Aquí continuar ja val true (l'hem posat al final de l'última volta del for).
        do {
            System.out.print("Dis-me l'edat a buscar: ");
            if (sc.hasNextInt()) {
                edat = sc.nextInt();
                if (edat > 0 && edat < 150) {
                    continuar = false;
                } else {
                    System.out.println("Error. Introdueix un nombre entre 1 i 149! ");
                }
            } else {
                System.out.println("Error. Introdueix un enter! ");
            }
            sc.nextLine();
        } while (continuar);

        // Preparem les variables per a la cerca:
        // la bandera torna a true i index torna a la primera posició.
        continuar = true;
        index = 0;

        // 3) CERCA EN UN ARRAY: RECORREGUT PARCIAL
        // Diferència amb el recorregut total (exercicis 6 i 7):
        // ací NO cal mirar sempre totes les posicions. En el moment que trobem
        // l'edat, ja sabem la resposta i PAREM. Només arribarem al final
        // si l'edat no hi és (o si està just a l'última posició).
        //
        // Per això fem servir un while amb bandera en lloc d'un for:
        // el for està pensat per fer un nombre FIX de voltes.
        while (continuar) {
            // Comparem l'edat buscada amb la de la posició actual.
            if (edat == edats[index]) {
                trobat = true;
            }
            // Passem a la següent posició.
            index++;

            // CONDICIONS PER PARAR (n'hi ha prou amb que se'n complisca UNA):
            //   - trobat                 -> ja l'hem trobada, no cal seguir buscant.
            //   - index >= edats.length  -> hem mirat totes les posicions i no hi era.
            // La 2a condició és imprescindible: sense ella, si l'edat no hi és,
            // index arribaria a 10 i edats[10] provocaria ArrayIndexOutOfBoundsException.
            if (trobat || index >= edats.length) {
                continuar = false;
            }
        }

        // 4) MOSTRAR EL RESULTAT DE LA CERCA
        // Després del bucle, la variable trobat ens diu si l'edat hi era o no.
        if (trobat) {
            System.out.println("L'edat " + edat + " sí que és al llistat");
        } else {
            System.out.println("L'edat " + edat + " no és al llistat");
        }

        // Mostrem totes les edats (com a l'exercici 1) per poder comprovar el resultat.
        System.out.println("\n* Edats dels actors *");
        for (int i = 0; i < edats.length; i++) {
            System.out.println("Actor " + (i + 1) + ": " + edats[i] + " anys");
        }

    }

}