package pkg13_a00_arrays0;

import java.util.Scanner;

/*
 * REPTE - EXERCICI 14
 * Objectius:
 *   - Augmentar la mida d'un array
 *   - Fer una còpia d'un array en un altre
 *   - Canviar el nom d'un array
 *
 * valors: 369, -6, 0, 15, -8965, 478, 654, 58, -25, 32, 0, 9, -8, 17, 371, 414, -930
 * Fer un programa que inicialitzi un array amb els valors anteriors
 * i tingui la següent funcionalitat:
 * Redimensionar l'array anterior, augmentant la seva mida en 5 posicions.
 * Demanar introduir 5 dades més i les afegeix a continuació de les anteriors.
 * Imprimir les dades de l'array després d'afegir les 5 noves dades.
 */
public class Act14 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Array original, inicialitzat explícitament (17 valors).
        int valors[] = {369, -6, 0, 15, -8965, 478, 654, 58, -25, 32, 0, 9, -8, 17, 371, 414, -930};

        // Quantes posicions volem afegir.
        final int AUGMENT = 5;

        // IMPORTANT: un array, un cop creat, NO pot canviar de mida.
        // valors.length valdrà 17 per sempre. Per "fer-lo més gran" hem de:
        //   1) crear un array NOU més gran,
        //   2) copiar-hi les dades de l'antic,
        //   3) fer que la variable valors apunte a l'array nou.

        // Guardem la mida antiga abans de redimensionar: després de fer
        // valors = nouValors, valors.length ja valdrà 22 i no sabríem
        // a partir de quina posició comencen les posicions noves (buides).
        int midaAntiga = valors.length;

        // Bandera del bucle de validació (true = encara no tenim un valor vàlid).
        boolean pendentValidar = true;

        System.out.println("* Array original (" + valors.length + " posicions) *");
        for (int i = 0; i < valors.length; i++) {
            System.out.println((i + 1) + ": " + valors[i]);
        }

        // 1) CREAR UN ARRAY NOU MÉS GRAN
        // Mida = 17 + 5 = 22 posicions. Java les posa totes a 0.
        int nouValors[] = new int[valors.length + AUGMENT];

        // 2) FER UNA CÒPIA D'UN ARRAY EN UN ALTRE (element a element)
        // Recorrem l'array ANTIC (el més xicotet) i copiem cada valor
        // a la MATEIXA posició de l'array nou.
        // La condició és i < valors.length (17), NO i < nouValors.length (22):
        // si arribàrem a 22, faríem valors[17], que no existeix
        // -> ArrayIndexOutOfBoundsException.
        for (int i = 0; i < valors.length; i++) {
            nouValors[i] = valors[i];
        }
        // Ara nouValors té els 17 valors originals a les posicions 0..16
        // i les posicions 17..21 lliures (valen 0).

        // 3) CANVIAR EL NOM D'UN ARRAY
        // La variable valors deixa d'apuntar a l'array antic (17 posicions)
        // i passa a apuntar a l'array nou (22 posicions).
        // NO es copia res: les dues variables (valors i nouValors) apunten
        // ara a les MATEIXES dades. Si modifiquem valors[0], nouValors[0]
        // també canvia, perquè és el mateix array.
        // L'array antic de 17 posicions ja no el fa servir ningú:
        // Java l'elimina automàticament de la memòria.
        valors = nouValors;

        // A partir d'ací treballem només amb valors, que ja té 22 posicions.

        // 4) DEMANAR LES 5 DADES NOVES I AFEGIR-LES A CONTINUACIÓ
        // La primera posició lliure és midaAntiga (17) i l'última valors.length - 1 (21).
        System.out.println();
        for (int i = midaAntiga; i < valors.length; i++) {
            pendentValidar = true;
            do {
                // (i - midaAntiga + 1) converteix la posició 17..21 en 1..5
                // perquè l'usuari veja "valor 1 de 5", "valor 2 de 5"...
                System.out.print("Introdueix el valor " + (i - midaAntiga + 1)
                        + " de " + AUGMENT + ": ");
                if (sc.hasNextInt()) {
                    valors[i] = sc.nextInt();
                    pendentValidar = false; // valor correcte -> eixim del do-while
                } else {
                    System.out.println("Error. Introdueix un enter! ");
                }
                sc.nextLine(); // neteja el buffer
            } while (pendentValidar);
        }

        // 5) IMPRIMIR L'ARRAY DESPRÉS D'AFEGIR LES DADES
        // valors.length ara val 22: el recorregut arriba fins al final del nou array.
        System.out.println("\n* Array redimensionat (" + valors.length + " posicions) *");
        for (int i = 0; i < valors.length; i++) {
            System.out.println((i + 1) + ": " + valors[i]);
        }
    }
}