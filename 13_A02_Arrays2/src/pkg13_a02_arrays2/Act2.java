package pkg13_a02_arrays2;

import java.util.Random;
import java.util.Scanner;

/*
 * EXERCICI 2
 * Objectius:
 *   - Declarar i crear l'array sense inicialitzar-lo
 *   - Recorregut de les dades d'un array
 *   - Cerca en un array:
 *       Recorregut total
 *       Recorregut parcial
 *
 * Programa Java que ompli un array de 10 números enters amb valors aleatoris
 * entre 1 i 10 (inclosos). A continuació s'ha de mostrar el contingut de l'array.
 * Desprès s'ha de buscar i mostrar la quantitat de números 5 que es troben a l'array.
 * Finalment s'ha de demanar un número a l'usuari i mostrar un missatge indicant
 * si el número introduït es troba a l'array o no. Si s'ha trobat, el missatge
 * ha d'indicar la primera posició on s'ha trobat.
 * Sortida:
 * Valors de l'array:
 * numero[0]= 7
 * numero[1]= 6
 * ...
 * numero[9]= 7
 * Quantitat de 5: 1
 * Introduir un número:
 * 6
 * El número 6 es troba a la posició 1
 */
public class Act2 {

    public static void main(String[] args) {
        Random rnd = new Random();
        Scanner sc = new Scanner(System.in);

        // Array de 10 enters, creat sense inicialitzar (Java posa 0 a totes les posicions).
        int valors[] = new int[10];

        // contador5    -> COMPTADOR de quantes vegades apareix el 5 (comença a 0)
        // numeroBuscar -> el número que introduirà l'usuari
        // index        -> posició que estem mirant durant la cerca parcial.
        //                 En acabar la cerca, ens dirà ON l'hem trobat.
        int contador5 = 0, numeroBuscar = 0, index = 0;

        // Bandera dels bucles (validació i cerca).
        boolean continuar = true;

        // 1) EMPLENAR L'ARRAY AMB VALORS ALEATORIS
        // nextInt(1, 11) genera un enter entre 1 (inclòs) i 11 (EXCLÒS): de 1 a 10.
        for (int i = 0; i < valors.length; i++) {
            valors[i] = rnd.nextInt(1, 11);
        }

        // 2) MOSTRAR L'ARRAY
        // Mostrem la posició real (i), començant per 0, com a l'exemple de sortida.
        System.out.println("Valors de l'array:");
        for (int i = 0; i < valors.length; i++) {
            System.out.println("numero[" + i + "]= " + valors[i]);
        }

        // 3) COMPTAR ELS 5 -> CERCA AMB RECORREGUT TOTAL
        // Per saber QUANTS 5 hi ha, hem de mirar TOTES les posicions:
        // si paràrem en trobar el primer, no sabríem si n'hi ha més.
        for (int i = 0; i < valors.length; i++) {
            if (valors[i] == 5) {
                contador5++;
            }
        }
        System.out.println("Quantitat de 5: " + contador5);

        // 4) DEMANAR EL NÚMERO A BUSCAR I VALIDAR-LO
        // Només acceptem de 1 a 10: és el rang dels valors aleatoris,
        // qualsevol altre número segur que no hi seria.
        do {
            System.out.print("Introdueix un número: ");
            if (sc.hasNextInt()) {
                numeroBuscar = sc.nextInt();
                if (numeroBuscar > 0 && numeroBuscar <= 10) {
                    continuar = false;
                } else {
                    System.out.println("Ha de ser un enter entre 1 i 10");
                }
            } else {
                System.out.println("Ha de ser un nombre enter!");
                sc.nextLine(); // BUIDAR BUFFER (si no, bucle infinit)
            }
        } while (continuar);

        // Tornem a posar la bandera a true per fer-la servir a la cerca.
        continuar = true;

        // 5) BUSCAR EL NÚMERO -> CERCA AMB RECORREGUT PARCIAL (AMB WHILE)
        // Ara només volem saber SI hi és i la PRIMERA posició.
        // En trobar-lo, PAREM: les posicions següents ja no importen.
        //
        // El bucle continua MENTRE es complisquen les dues condicions:
        //   - continuar             -> encara no l'hem trobat
        //   - index < valors.length -> encara queden posicions per mirar
        //     (sense aquesta condició, si el número no hi és, arribaríem a
        //      valors[10] -> ArrayIndexOutOfBoundsException)
        while (continuar && index < valors.length) {
            if (valors[index] == numeroBuscar) {
                // Trobat! Parem SENSE incrementar index:
                // així index es queda amb la posició on l'hem trobat.
                continuar = false;
            } else {
                // No és aquest: passem a la posició següent.
                index++;
            }
        }

        // 6) MOSTRAR EL RESULTAT
        // Com sabem si l'hem trobat? Mirant ON s'ha aturat index:
        //   - index < valors.length  -> hem parat abans del final: l'hem trobat a index.
        //   - index == valors.length -> hem mirat-ho tot sense trobar-lo.
        if (index < valors.length) {
            System.out.println("El número " + numeroBuscar + " es troba a la posició " + index);
        } else {
            System.out.println("El número " + numeroBuscar + " no està a l'array");
        }
    }

}