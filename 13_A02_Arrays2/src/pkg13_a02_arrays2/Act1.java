package pkg13_a02_arrays2;

import java.util.Scanner;

/*
 * EXERCICI 1
 * Objectius:
 *   - Declarar i crear l'array sense inicialitzar-lo
 *   - Recorregut de les dades d'un array
 *
 * Programa Java que llegeixi per teclat 3 línies i les guardi en un array.
 * A continuació ha de mostrar els valors guardats a l'array.
 * Després ha de calcular la quantitat total de caràcters que sumen
 * les tres línies guardades.
 * Sortida:
 * Lectura de les línies:
 * línia[0]= Pedro Picapiedra
 * línia[1]= Pablo Mármol
 * línia[2]= Perico Palotes
 * Suma de lletres: 42
 *
 * Ampliació: Demana a l'usuari quantes línies vol introduir a l'array
 * (permet fins a 100 frases).
 */
public class Act1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // DECLARAR L'ARRAY SENSE CREAR-LO ENCARA
        // Diem que frases serà un array de String, però NO li donem mida,
        // perquè encara no sabem quantes frases voldrà l'usuari (ampliació).
        // L'array es crearà més avall, quan ja tinguem aquesta dada.
        String frases[];

        // lletresTotal  -> ACUMULADOR: suma dels caràcters de totes les frases (comença a 0)
        // frasesTotals  -> quantes frases vol introduir l'usuari (serà la mida de l'array)
        int lletresTotal = 0, frasesTotals = 0;

        // Bandera del bucle de validació (true = encara no tenim un número vàlid).
        boolean continuar = true;

        // 1) DEMANAR QUANTES FRASES (ampliació) I VALIDAR-HO
        do {
            System.out.print("Dis-me el total de frases: ");
            if(sc.hasNextInt()){
                frasesTotals = sc.nextInt();
                // Validem el rang: com a mínim 1 i com a màxim 100 (ho diu l'enunciat).
                if (frasesTotals > 0 && frasesTotals <= 100){
                    continuar = false; // número correcte -> eixim del bucle
                } else {
                    System.out.println("Ha de ser un enter entre 1 i 100");
                }
            } else {
                System.out.println("Ha de ser un nombre enter!");
                // Si NO és un enter, l'hem de treure del buffer obligatòriament:
                // si no, hasNextInt() el tornaria a trobar i diria false
                // eternament -> bucle infinit.
                sc.nextLine(); // BUIDAR BUFFER
            }
            // Quan SÍ és un enter, no cal buidar el buffer dins del bucle:
            // si cal tornar a demanar, hasNextInt() salta els salts de línia pendents.
        } while (continuar);

        // CREAR L'ARRAY ara que ja sabem la mida.
        // Totes les posicions comencen valent null (encara no hi ha cap frase).
        frases = new String[frasesTotals];

        // MOLT IMPORTANT: després de nextInt() queda un \n al buffer.
        // Si no el llevàrem, el primer sc.nextLine() del bucle següent
        // el llegiria com si fóra una frase BUIDA, i l'usuari no podria
        // escriure la frase 1.
        sc.nextLine(); // BUIDAR BUFFER

        // 2) INTRODUIR LES FRASES
        // Recorregut de l'array amb length: omplim totes les posicions.
        // Fem servir nextLine() (i no next()) perquè una frase té espais
        // i volem llegir la línia sencera.
        for (int i = 0; i < frases.length; i++) {
            System.out.print("Dis-me la frase " + (i + 1) + ": ");
            frases[i] = sc.nextLine();
        }

        // 3) MOSTRAR LES FRASES
        // Ací mostrem la posició REAL de l'array (i), començant per 0,
        // perquè així ho demana l'exemple de sortida: línia[0], línia[1]...
        System.out.println("Lectura de les línies:");
        for (int i = 0; i < frases.length; i++) {
            System.out.println("línia[" + i + "]= " + frases[i]);
        }

        // 4) COMPTAR LES LLETRES DE LES FRASES (recorregut total)
        // frases[i]          -> la frase que hi ha a la posició i
        // frases[i].length() -> quants caràcters té aquesta frase
        // Compte amb la diferència:
        //   frases.length      -> SENSE parèntesis: mida de l'ARRAY (quantes frases)
        //   frases[i].length() -> AMB parèntesis: mida d'un STRING (quantes lletres)
        // length() compta TOTS els caràcters, també els espais:
        // "Pedro Picapiedra" són 16 (15 lletres + 1 espai). Per això l'exemple dona 42.
        for (int i = 0; i < frases.length; i++) {
            lletresTotal += frases[i].length(); // acumulem
        }

        System.out.println("Suma de lletres: " + lletresTotal);
    }

}