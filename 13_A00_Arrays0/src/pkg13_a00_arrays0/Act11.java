package pkg13_a00_arrays0;

import java.util.Scanner;

/*
 * EXERCICI 11
 * Objectius:
 *   - Cerca en un array: Recorregut parcial
 *
 * Fer un programa que demani introduir 10 valors enters i no accepti valors repetits.
 * Si un valor ja ha estat introduit, s'haurà de tornar a demanar.
 * Els valors s'hauran d'emmagatzemar en un array.
 * S'han d'imprimir els valors.
 */
public class Act11 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Array de 10 enters, creat sense inicialitzar (Java posa 0 a totes les posicions).
        int valors[] = new int[10];

        // valor -> el número que acaba d'escriure l'usuari (encara no sabem si el guardarem)
        // index -> posició que estem mirant durant la CERCA de repetits
        int valor, index = 0;

        // continuar -> bandera del bucle de validació (true = encara no tenim un valor vàlid)
        // repetit   -> resultat de la cerca: true si el valor ja és a l'array
        boolean continuar = true, repetit = false;

        // 1) OMPLIR L'ARRAY SENSE REPETITS
        // La i indica la posició que estem omplint. Només avança quan
        // el valor és correcte (és un enter i NO està repetit).
        for (int i = 0; i < valors.length; i++) {
            do {
                System.out.print("Dis-me el valor " + (i + 1) + ": ");
                if (sc.hasNextInt()) {
                    valor = sc.nextInt();

                    // CERCA EN UN ARRAY: RECORREGUT PARCIAL
                    // Comprovem si valor ja és a l'array. És parcial per DUES raons:
                    //
                    //   a) index < i -> només mirem les posicions JA OMPLIDES (de 0 a i-1).
                    //      MOLT IMPORTANT: si miràrem tot l'array (fins a valors.length),
                    //      les posicions encara buides valen 0, i si l'usuari escrivia un 0
                    //      el programa diria que està repetit encara que fóra el primer!
                    //
                    //   b) !repetit  -> si el trobem, PAREM: ja sabem que està repetit
                    //      i no cal mirar les posicions que queden.
                    //
                    // Si i val 0 (primer valor), index < 0 és fals des del principi:
                    // no entrem al bucle, perquè no hi ha res amb què comparar.
                    while (!repetit && index < i) {
                        if (valor == valors[index]) {
                            repetit = true;
                        }
                        index++;
                    }

                    if (!repetit) {
                        // No està repetit -> el guardem a la posició i i eixim del do-while.
                        valors[i] = valor;
                        continuar = false;
                    } else {
                        // Està repetit -> NO el guardem; el do-while tornarà a demanar-lo.
                        System.out.println("Error. El valor " + valor + " ja l'has introduït! ");
                    }
                } else {
                    System.out.println("Error. Introdueix un enter! ");
                }
                sc.nextLine(); // neteja el buffer

                // Reiniciem les variables de la cerca per al PRÒXIM intent:
                // si no ho férem, a la següent cerca repetit seguiria a true
                // o index començaria a mitjan array.
                repetit = false;
                index = 0;
            } while (continuar);

            // Tornem a posar la bandera a true per al següent valor.
            continuar = true;
        }

        // 2) MOSTRAR ELS VALORS (recorregut total: l'array està totalment ocupat)
        System.out.println("\n* Valors introduïts *");
        for (int i = 0; i < valors.length; i++) {
            System.out.println("Valor " + (i + 1) + ": " + valors[i]);
        }

    }

}