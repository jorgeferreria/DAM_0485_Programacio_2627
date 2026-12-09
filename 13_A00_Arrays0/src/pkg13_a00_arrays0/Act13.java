package pkg13_a00_arrays0;

import java.util.Random;
import java.util.Scanner;

/*
 * EXERCICI 13
 * Objectius:
 *   - Cerca en un array: Recorregut parcial
 *   - Fer una còpia d'un array en un altre
 *
 * Fer un programa que demani introduir 5 paraules, les emmagatzemi en un array.
 * Les paraules s'hauran d'emmagatzemar en un nou array però ordenades de forma aleatòria.
 * Ves imprimint a mida que es van generant els nombres, per saber què està passant.
 * Finalment s'hauran d'imprimir els dos arrays.
 * 1a part de la sortida:
 * Introdueix la paraula 1
 * quien
 * ...
 * Provant quien per a la posició 2
 *
 * Provant mucho per a la posició 5
 *
 * Provant abarca per a la posició 5
 * Ja hi ha una paraula a la posició 5
 * ...
 */
public class Act13 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        // Array original: 5 paraules, creat sense inicialitzar.
        // ATENCIÓ: en un array de String, les posicions buides NO valen 0
        // sinó null (vol dir "aquí no hi ha cap text").
        String paraules[] = new String[5];

        // Línia per fer proves ràpides sense haver d'escriure les 5 paraules cada vegada:
        // si la descomenteu (i comenteu l'anterior i el primer for), l'array ja ve ple.
//        String paraules[] = {"p1", "p2", "p3", "p4", "p5"};

        // Array de destí: mateixa mida que l'original.
        // Al principi totes les seues posicions valen null (totes lliures).
        String paraulesAleatories[] = new String[paraules.length];

        // paraula  -> el text que acaba d'escriure l'usuari
        // aleatori -> posició aleatòria de destí que estem provant
        // index    -> posició que estem mirant durant la cerca de repetits
        String paraula;
        int aleatori, index = 0;
        boolean continuar = true, repetit = false;

        // 1) DEMANAR LES 5 PARAULES (sense repetides)
        // És la mateixa estructura que l'exercici 11.
        // (L'enunciat no demana que no es repetisquen, és un extra.)
        for (int i = 0; i < paraules.length; i++) {
            do {
                System.out.println("Introdueix la paraula " + (i + 1));
                paraula = sc.nextLine();

                // CERCA PARCIAL: només mirem les posicions ja omplides (index < i)
                // i parem si la trobem (!repetit).
                // equalsIgnoreCase compara textos sense tenir en compte majúscules:
                // "Casa" i "casa" es consideren la mateixa paraula.
                // (Els String es comparen amb equals/equalsIgnoreCase, MAI amb ==.)
                while (!repetit && index < i) {
                    if (paraula.equalsIgnoreCase(paraules[index])) {
                        System.out.println(paraula + " ja és a la posició " + (index + 1));
                        repetit = true;
                    }
                    index++;
                }
                if (!repetit) {
                    paraules[i] = paraula;
                    continuar = false;
                }
                // Reiniciem les variables de la cerca per al pròxim intent.
                repetit = false;
                index = 0;
            } while (continuar);
            continuar = true;
        }

        System.out.println();

        // 2) COPIAR LES PARAULES A UN ALTRE ARRAY EN ORDRE ALEATORI
        // FER UNA CÒPIA D'UN ARRAY EN UN ALTRE: es fa element a element.
        // Recorrem l'array original en ordre (i = 0, 1, 2...) i, per a cada paraula,
        // busquem una posició ALEATÒRIA LLIURE de l'array de destí on posar-la.
        for (int i = 0; i < paraules.length; i++) {
            do {
                // Posició aleatòria entre 0 i paraules.length - 1 (de 0 a 4).
                aleatori = rnd.nextInt(paraules.length);
                System.out.println("Provant " + paraules[i]
                        + " per a la posició " + (aleatori + 1));

                // Com sabem si una posició està lliure? Si encara val null,
                // ningú hi ha posat cap paraula.
                // (Per comparar amb null SÍ que es fa servir ==.)
                if (paraulesAleatories[aleatori] == null) {
                    // Lliure -> hi copiem la paraula i passem a la següent.
                    paraulesAleatories[aleatori] = paraules[i];
                    continuar = false;
                } else {
                    // Ocupada -> el do-while provarà una altra posició aleatòria
                    // per a la MATEIXA paraula.
                    System.out.println("Ja hi ha una paraula a la posició " + (aleatori + 1));
                }
                System.out.println(); // línia en blanc entre intents (com a l'exemple)
            } while (continuar);
            continuar = true;
        }
        // Igual que a l'exercici 12: l'última paraula pot necessitar molts intents,
        // perquè només queda UNA posició lliure.

        // 3) IMPRIMIR ELS DOS ARRAYS (recorregut total: tots dos estan plens)
        System.out.println("* Paraules en l'ordre original *");
        for (int i = 0; i < paraules.length; i++) {
            System.out.println((i + 1) + ": " + paraules[i]);
        }

        System.out.println("\n* Paraules en ordre aleatori *");
        for (int i = 0; i < paraulesAleatories.length; i++) {
            System.out.println((i + 1) + ": " + paraulesAleatories[i]);
        }
    }
}