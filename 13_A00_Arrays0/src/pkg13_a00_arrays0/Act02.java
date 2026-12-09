package pkg13_a00_arrays0;

/*
* EXERCICI 2
* Objectius:
*   - Declarar i inicialitzar l'array al moment de crear-lo: inicialització explícita
*   - Recorregut de les dades d'un array: length
*   - Array totalment ocupat
*
* Crear un programa que tingui emmagatzemades en un array les temperatures
* registrades els dies 1 de cada mes durant un any i que s'indiquen a continuació:
* temperatures: 2.5, 7.5, 9.65, 15.05, 19.25, 24.9, 29.0, 27.5, 22.0, 17, 11.2, 9.2
* S'han d'imprimir totes les temperatures mostrant el següent per consola:
* temperatures[1] = 2,50
* temperatures[2] = 7,50
* ...
* temperatures[12] = 9,20
*
* Tot seguit imprimir la temperatura dels mesos senars mostrant el següent per consola:
* * Temperatures dels mesos senars *
* Mes 1: 2,50
* Mes 3: 9,65
* ...
* Mes 11: 11,20
*/

public class Act02 {

    public static void main(String[] args) {

        // DECLARAR I INICIALITZAR L'ARRAY AL MOMENT DE CREAR-LO (inicialització explícita)
        // Posem els valors directament entre claus { }, separats per comes.
        // No cal indicar la mida ni fer servir "new": Java compta els valors (12)
        // i crea un array de 12 posicions (de la 0 a la 11) ja ple.
        // Com que totes les posicions tenen valor -> array totalment ocupat.
        //
        // Nota 1: els claudàtors poden anar darrere del nom (temperatures[])
        //         o darrere del tipus (double[] temperatures). Les dues formes són vàlides,
        //         però la més habitual en Java és double[] temperatures.
        // Nota 2: el valor 17 està escrit com a enter, però com que l'array és de tipus
        //         double, Java el converteix automàticament a 17.0.
        double temperatures[]
                = {2.5, 7.5, 9.65, 15.05, 19.25, 24.9, 29.0, 27.5, 22.0, 17, 11.2, 9.2};

        // RECORREGUT TOTAL DE L'ARRAY amb length
        // temperatures.length val 12 (el nombre d'elements de l'array).
        // La i va de 0 a 11 -> passem per TOTES les posicions.
        // Mostrem (i + 1) perquè els mesos es compten de l'1 al 12,
        // però les posicions de l'array van de la 0 a la 11:
        //   posició 0 -> mes 1 (gener), posició 1 -> mes 2 (febrer)... posició 11 -> mes 12 (desembre)
        //
        // IMPRIMIR AMB FORMAT: printf
        // printf escriu el text substituint cada "%..." pel valor corresponent, en ordre:
        //   %d   -> un número enter          (aquí: i + 1)
        //   %.2f -> un número real amb 2 decimals (aquí: temperatures[i]) -> 2.5 es mostra 2,50
        //   %n   -> salt de línia (com el "ln" de println)
        // Si l'ordinador està configurat en català o castellà, printf posa la coma decimal.
        for (int i = 0; i < temperatures.length; i++) {
            System.out.printf("temperatures[%d] = %.2f%n", i + 1, temperatures[i]);
        }

        // MESOS SENARS (1, 3, 5, 7, 9, 11) -> 1a FORMA: recórrer-ho tot i filtrar amb un if
        // Recorrem totes les posicions, però només imprimim quan es compleix la condició.
        // Compte! Un mes SENAR està en una posició PARELLA de l'array:
        //   mes 1 -> posició 0, mes 3 -> posició 2, mes 5 -> posició 4...
        // Per això la condició és i % 2 == 0 (posició parella), no i % 2 != 0.
        // (% és el residu de la divisió: si i % 2 dona 0, la i és parella.)
        System.out.println("\n* Temperatures dels mesos senars *");
        for (int i = 0; i < temperatures.length; i++) {
            if (i % 2 == 0) {
                System.out.printf("Mes %d: %.2f%n", i + 1, temperatures[i]);
            }
        }

        // ---------- EXTRA (no ho demana l'enunciat) ----------

        // MESOS PARELLS (2, 4, 6, 8, 10, 12) -> 2a FORMA: saltar posicions directament
        // En lloc de passar per totes les posicions i preguntar amb un if,
        // fem que la i comence a 1 i avance de 2 en 2 (i += 2):
        //   i = 1, 3, 5, 7, 9, 11 -> mesos 2, 4, 6, 8, 10, 12
        // Fa el mateix que la 1a forma, però dona la meitat de voltes i no necessita if.
        // Quan arriba a i = 13, la condició i < 12 és falsa i el bucle s'atura:
        // mai no accedim a una posició que no existeix.
        System.out.println("\n* Temperatures dels mesos parells *");
        for (int i = 1; i < temperatures.length; i += 2) {
            System.out.printf("Mes %d: %.2f%n", i + 1, temperatures[i]);
        }

        // RECORREGUT EN ORDRE INVERS (del desembre al gener)
        // Comencem per l'ÚLTIMA posició, que és temperatures.length - 1 (= 11),
        // i anem restant 1 (i--) fins arribar a la posició 0 (i >= 0).
        // Compte! Si comencem a temperatures.length (= 12) en lloc de length - 1,
        // intentarem accedir a temperatures[12], que no existeix
        // -> error ArrayIndexOutOfBoundsException.
        System.out.println("\n* Temperatures en ordre decreixent de mes *");
        for (int i = temperatures.length - 1; i >= 0; i--) {
            System.out.printf("temperatures[%d] = %.2f%n", i + 1, temperatures[i]);
        }
        
        
    }
    
}
