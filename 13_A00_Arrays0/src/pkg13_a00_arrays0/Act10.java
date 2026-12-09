package pkg13_a00_arrays0;

/*
 * EXERCICI 10
 * Objectius:
 *   - Cerca en un array: Recorregut total
 *   - Array parcialment ocupat (comptador de posicions ocupades)
 *
 * valors: 369, -6, 0, 15, -8965, 478, 654, 58, -25, 32, 0, 9, -8, 17, 371, 414, -930
 * Fer un programa que inicialitzi un array amb els valors anteriors
 * i tingui la següent funcionalitat:
 * Ha de separar els valors positius o 0, dels negatius i emmagatzemar-los
 * en dos nous arrays diferents.
 * Després s'han d'imprimir les dades dels dos arrays.
 */
public class Act10 {

    public static void main(String[] args) {
        // Array original, inicialitzat explícitament amb els 17 valors de l'enunciat.
        int valors[] = {369, -6, 0, 15, -8965, 478, 654, 58, -25, 32, 0, 9, -8, 17, 371, 414, -930};

        // DOS ARRAYS NOUS per separar els valors.
        // Quina mida els donem? ABANS de recórrer l'array no sabem quants
        // positius ni quants negatius hi haurà. Pensem en el CAS PITJOR:
        // podria ser que TOTS els valors foren positius (o tots negatius).
        // Per això cada array té la mateixa mida que l'original (valors.length = 17):
        // així segur que mai no ens quedarem sense lloc.
        // Conseqüència: tots dos arrays quedaran PARCIALMENT OCUPATS
        // (en farem servir només una part de les 17 posicions).
        int positius[] = new int[valors.length];
        int negatius[] = new int[valors.length];

        // COMPTADORS DE POSICIONS OCUPADES: un per a CADA array.
        // Cadascun indica:
        //   1) a quina posició s'ha de guardar el pròxim valor d'aquell array, i
        //   2) quants valors hi hem guardat fins ara.
        // Han de ser independents: si un valor va a positius, el comptador
        // de negatius NO s'ha de moure (i al revés).
        int indexPositius = 0, indexNegatius = 0;

        // RECORREGUT TOTAL de l'array original: cal mirar TOTS els valors
        // per decidir a quin array nou va cadascun.
        for (int i = 0; i < valors.length; i++) {
            if (valors[i] >= 0) {
                // Positiu o zero -> el guardem a la primera posició lliure de positius.
                positius[indexPositius] = valors[i];
                indexPositius++; // positius té un element més
            } else {
                // Negatiu -> el guardem a la primera posició lliure de negatius.
                negatius[indexNegatius] = valors[i];
                indexNegatius++; // negatius té un element més
            }
        }
        // Atenció: la i recorre valors, però cada array nou té el SEU propi índex.
        // Per això NO podem fer positius[i] = valors[i]: deixaríem forats
        // (posicions buides amb 0) entre els valors guardats.

        // MOSTRAR LES DADES DELS DOS ARRAYS
        // Només recorrem les posicions OCUPADES: fins a indexPositius / indexNegatius,
        // NO fins a .length. Si arribàrem fins a .length, veuríem moltes posicions
        // amb 0 que no són dades reals sinó posicions buides de l'array.
        System.out.println("Llistat de nombres positius o zero (" + indexPositius + " valors):");
        for (int i = 0; i < indexPositius; i++) {
            System.out.println(positius[i]);
        }
        System.out.println("\nLlistat de nombres negatius (" + indexNegatius + " valors):");
        for (int i = 0; i < indexNegatius; i++) {
            System.out.println(negatius[i]);
        }
    }

}