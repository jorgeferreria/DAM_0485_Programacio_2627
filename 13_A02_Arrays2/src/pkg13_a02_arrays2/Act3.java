package pkg13_a02_arrays2;

import java.util.Random;
import java.util.Scanner;

/*
 * EXERCICI 3
 * Objectius:
 *   - Declarar i crear l'array sense inicialitzar-lo
 *   - Recorregut de les dades d'un array
 *   - Cerca en un array: Recorregut total
 *
 * Programa Java que inicialitzi un array de 5 números amb decimals de forma
 * aleatoria amb valors entre 10.0 (inclòs) i 30.0 (no inclòs).
 * A continuació s'han de mostrar els valors de l'array.
 * Després s'ha de demanar a l'usuari un número amb decimals i mostrar quants
 * valors de l'array són més grans, quants són més petits i quants són iguals
 * respecte el valor introduït.
 * Sortida:
 * Mostrar els valors:
 * numeros[0]= 16,508616
 * numeros[1]= 29,011490
 * numeros[2]= 11,618566
 * numeros[3]= 23,667126
 * numeros[4]= 16,284810
 * Introduïr un número:
 * 18,3
 * N'hi ha 2 més grans, 3 més petits i 0 iguals
 */
public class Act3 {

    public static void main(String[] args) {
        Random rnd = new Random();
        Scanner sc = new Scanner(System.in);

        // Array de 5 reals (double), creat sense inicialitzar (Java posa 0.0 a totes les posicions).
        double valors[] = new double[5];

        // Constants amb el rang dels valors aleatoris.
        final double NUM_MIN = 10.0, NUM_MAX = 30.0;

        // TRES COMPTADORS, un per a cada cas possible. Tots comencen a 0.
        int contMajors = 0, contMenors = 0, contIguals = 0;

        double numeroBuscar = 0;
        boolean continuar = true;

        // 1) EMPLENAR L'ARRAY AMB REALS ALEATORIS
        // nextDouble(10.0, 30.0) genera un real entre 10.0 (inclòs) i 30.0 (EXCLÒS),
        // tal com demana l'enunciat.
        for (int i = 0; i < valors.length; i++) {
            valors[i] = rnd.nextDouble(NUM_MIN, NUM_MAX);
        }

        // 2) MOSTRAR L'ARRAY
        // printf amb %f mostra el real amb 6 decimals (com a l'exemple: 16,508616).
        //   %d -> enter (la posició)   %f -> real   %n -> salt de línia
        System.out.println("Mostrar els valors:");
        for (int i = 0; i < valors.length; i++) {
            System.out.printf("numeros[%d]= %f%n", i, valors[i]);
        }

        // 3) DEMANAR EL NÚMERO I VALIDAR-LO
        // Recordeu: en un ordinador en català o castellà, els decimals van amb COMA (18,3).
        do {
            System.out.print("Introdueix un número (amb coma, ex: 18,3): ");
            if (sc.hasNextDouble()) {
                numeroBuscar = sc.nextDouble();
                // Només acceptem números dins del mateix rang que els aleatoris.
                if (numeroBuscar >= NUM_MIN && numeroBuscar < NUM_MAX) {
                    continuar = false;
                } else {
                    System.out.printf("Ha de ser un nombre entre %.1f (inclòs) i %.1f (no inclòs)%n",
                            NUM_MIN, NUM_MAX);
                }
            } else {
                System.out.println("Ha de ser un nombre real!");
                sc.nextLine(); // BUIDAR BUFFER (si no, bucle infinit)
            }
        } while (continuar);

        // 4) COMPARAR AMB TOTS ELS VALORS -> CERCA AMB RECORREGUT TOTAL
        // Hem de mirar TOTES les posicions: cada valor ha d'anar a parar
        // a un dels tres comptadors.
        // Amb if / else if / else, cada valor entra en UN SOL cas:
        //   - menor que el número -> contMenors
        //   - major que el número -> contMajors
        //   - si no és ni menor ni major, per força és igual -> contIguals
        // Així, al final, contMenors + contMajors + contIguals = 5 (valors.length).
        //
        // Curiositat: és MOLT difícil que algun siga igual, perquè els aleatoris
        // tenen molts decimals (16,508616...) i l'usuari n'escriu pocs (18,3).
        for (int i = 0; i < valors.length; i++) {
            if (valors[i] < numeroBuscar) {
                contMenors++;
            } else if (valors[i] > numeroBuscar) {
                contMajors++;
            } else {
                contIguals++;
            }
        }

        System.out.println("N'hi ha " + contMajors + " més grans, " + contMenors
                + " més petits i " + contIguals + " iguals");
    }

}