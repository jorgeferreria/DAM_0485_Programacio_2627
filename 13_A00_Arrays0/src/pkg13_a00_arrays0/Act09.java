package pkg13_a00_arrays0;

import java.util.Random;

/*
 * EXERCICI 9
 * Objectius:
 *   - Cerca en un array: Recorregut total
 *   - Array auxiliar per guardar comptadors
 *
 * Crear un programa que generi 50 nombres aleatoris entre 1 i 6
 * i els emmagatzemi en un array de tipus int.
 * El programa ha de mostrar quantes vegades ha sortit cadascun dels valors
 * aleatoris i quin (o quins) ha estat el valor que més vegades s'ha repetit.
 * Finalitzar dient el número de repeticions.
 */
public class Act09 {

    public static void main(String[] args) {
        // VARIABLES
        // Random és la classe de Java que genera nombres aleatoris.
        Random rnd = new Random();

        // Constants:
        //   MAX_VALORS -> quantes tirades farem (50)
        //   MIN_VALUE  -> valor aleatori més xicotet (1)
        //   MAX_VALUE  -> valor aleatori més gran (6)
        final int MAX_VALORS = 50, MIN_VALUE = 1, MAX_VALUE = 6;

        // Array principal: guarda les 50 tirades.
        int tirades[] = new int[MAX_VALORS];

        // ARRAY AUXILIAR PER GUARDAR COMPTADORS
        // Necessitem un comptador per a CADA valor possible (1, 2, 3, 4, 5 i 6).
        // En lloc de declarar 6 variables (cont1, cont2... cont6), fem un array
        // amb una posició per a cada valor.
        // Mida = MAX_VALUE - MIN_VALUE + 1 = 6 - 1 + 1 = 6 posicions.
        // Com que és un array d'int creat amb new, totes les posicions comencen a 0:
        // és just el que volem, perquè encara no hem comptat res.
        //
        // RELACIÓ ENTRE VALOR I POSICIÓ del comptador:
        //   valor 1 -> contadors[0]
        //   valor 2 -> contadors[1]
        //   ...
        //   valor 6 -> contadors[5]
        // Fórmula: posició = valor - MIN_VALUE   |   valor = posició + MIN_VALUE
        int contadors[] = new int[MAX_VALUE - MIN_VALUE + 1];

        // maxRepetit -> quantes vegades ha sortit el valor (o valors) més repetit
        int maxRepetit;

        // CODI

        // 1) GENERAR LES 50 TIRADES ALEATÒRIES
        // nextInt(origen, límit) genera un enter entre origen (inclòs)
        // i límit (EXCLÒS). Per això posem MAX_VALUE + 1: així el 6 també pot sortir.
        for (int i = 0; i < tirades.length; i++) {
            tirades[i] = rnd.nextInt(MIN_VALUE, MAX_VALUE + 1);
        }

        // 2) COMPTAR QUANTES VEGADES HA SORTIT CADA VALOR (recorregut total)
        // Per a cada tirada, fem servir el seu VALOR per saber QUIN comptador hem d'augmentar.
        // Exemple: si tirades[i] val 4 -> contadors[4 - 1] = contadors[3]++
        // Així, amb un sol bucle i sense cap if, comptem tots els valors alhora.
        for (int i = 0; i < tirades.length; i++) {
            contadors[tirades[i] - MIN_VALUE]++;
        }

        // 3) MOSTRAR QUANTES VEGADES HA SORTIT CADA VALOR
        // Recorrem l'array de comptadors. Per saber de quin valor és cada comptador,
        // fem l'operació inversa: valor = i + MIN_VALUE.
        System.out.println("* Vegades que ha sortit cada valor *");
        for (int i = 0; i < contadors.length; i++) {
            System.out.println("El " + (i + MIN_VALUE) + " ha sortit " + contadors[i] + " vegades");
        }

        // 4) BUSCAR EL NOMBRE MÀXIM DE REPETICIONS (recorregut total)
        // Mateixa tècnica que a l'exercici 6: suposem que el primer comptador
        // és el més gran i el comparem amb tots els altres.
        maxRepetit = contadors[0];
        for (int i = 1; i < contadors.length; i++) {
            if (maxRepetit < contadors[i]) {
                maxRepetit = contadors[i];
            }
        }

        // 5) MOSTRAR TOTS ELS VALORS QUE TENEN AQUEST MÀXIM (pot haver-hi empat)
        // Per què no ho fem tot al bucle anterior?
        // Perquè mentre l'estem recorrent encara NO sabem quin és el màxim final:
        // un valor que ara sembla el més repetit pot ser superat més endavant.
        // Per això fem DOS recorreguts:
        //   - 1r: trobar el màxim.
        //   - 2n: mostrar TOTS els valors que hi arriben (un, dos, o més si hi ha empat).
        System.out.println("\nValor/s que més s'han repetit:");
        for (int i = 0; i < contadors.length; i++) {
            if (contadors[i] == maxRepetit) {
                System.out.println("- " + (i + MIN_VALUE));
            }
        }
        System.out.println("Nombre de repeticions: " + maxRepetit);
    }

}