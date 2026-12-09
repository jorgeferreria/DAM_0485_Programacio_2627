package pkg13_a00_arrays0;

import java.util.Random;

/*
 * EXERCICI 12
 * Objectius:
 *   - Cerca en un array: Recorregut parcial
 *
 * Fer un programa que generi 10 nombres aleatoris entre 0 i 9, tots diferents,
 * emmagatzemats en un array. Ves imprimint a mida que es van generant els nombres,
 * per saber què està passant.
 * Finalment, s'hauran d'imprimir.
 * Exemple de sortida:
 * Generat 9 per a la posició 1
 *
 * Generat 3 per a la posició 2
 *
 * Generat 2 per a la posició 3
 *
 * Generat 2 per a la posició 4
 * 2 ja és a la posició 3
 *
 * Generat 8 per a la posició 4
 * ...
 * Els valors resultants són:
 * 9
 * 3
 * 2
 * 8
 * ...
 */
public class Act12 {

    public static void main(String[] args) {
        Random rnd = new Random();

        // Array de 10 enters, creat sense inicialitzar (Java posa 0 a totes les posicions).
        int valors[] = new int[10];

        // valor -> el número aleatori acabat de generar (encara no sabem si el guardarem)
        // index -> posició que estem mirant durant la CERCA de repetits
        int valor, index = 0;

        // continuar -> bandera del do-while (true = encara no tenim un valor vàlid)
        // repetit   -> resultat de la cerca: true si el valor ja és a l'array
        boolean continuar = true, repetit = false;

        // 1) OMPLIR L'ARRAY AMB VALORS ALEATORIS SENSE REPETITS
        // Mateixa idea que l'exercici 11, però ara els valors no els escriu l'usuari:
        // els genera el programa.
        //
        // Curiositat: volem 10 valors DIFERENTS entre 0 i 9, i només hi ha 10 valors
        // possibles. Per tant, al final l'array tindrà TOTS els números del 0 al 9,
        // desordenats. A les últimes posicions costarà cada vegada més "encertar"
        // un valor que no estiga ja (per a l'última posició només en queda 1 de lliure),
        // per això hi haurà més intents repetits al final.
        for (int i = 0; i < valors.length; i++) {
            do {
                // nextInt(10) genera un enter entre 0 (inclòs) i 10 (EXCLÒS): de 0 a 9.
                valor = rnd.nextInt(10);
                System.out.println("Generat " + valor + " per a la posició " + (i + 1));

                // CERCA EN UN ARRAY: RECORREGUT PARCIAL
                //   a) index < i -> només mirem les posicions JA OMPLIDES (de 0 a i-1).
                //   b) !repetit  -> si el trobem, PAREM: no cal seguir mirant.
                //
                // MOLT IMPORTANT en aquest exercici: el 0 és un valor possible.
                // Si miràrem tot l'array (fins a valors.length), les posicions buides
                // (que valen 0) farien creure que el 0 ja hi és. El 0 no es podria
                // guardar mai, i quan només quedara el 0 per posar,
                // el programa es quedaria en un BUCLE INFINIT.
                while (!repetit && index < i) {
                    if (valor == valors[index]) {
                        // L'hem trobat: informem de a quina posició és.
                        // (index + 1) perquè les persones comptem les posicions des de l'1.
                        System.out.println(valor + " ja és a la posició " + (index + 1));
                        repetit = true;
                    }
                    index++;
                }

                if (!repetit) {
                    // No està repetit -> el guardem a la posició i i eixim del do-while.
                    valors[i] = valor;
                    continuar = false;
                }
                // Si està repetit, no fem res: el do-while generarà un altre número
                // per a la MATEIXA posició i.

                System.out.println(); // línia en blanc entre intents (com a l'exemple)

                // Reiniciem les variables de la cerca per al pròxim intent.
                repetit = false;
                index = 0;
            } while (continuar);

            // Tornem a posar la bandera a true per a la següent posició.
            continuar = true;
        }

        // 2) MOSTRAR ELS VALORS RESULTANTS (recorregut total: l'array està totalment ocupat)
        System.out.println("Els valors resultants són: ");
        for (int i = 0; i < valors.length; i++) {
            System.out.println(valors[i]);
        }

    }

}