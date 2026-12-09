package pkg13_a00_arrays0;

import java.util.Scanner;

/*
* EXERCICI 3
* Objectius:
*   - Declarar i crear l'array sense inicialitzar-lo
*   - Manipular dades d'un array
*   - Array parcialment ocupat (comptador de posicions ocupades)
*
* Declarar i crear un array de nombres reals de mida 100.
* Demanar introduir valors reals fins que s'introdueix la paraula "fi"
* o s'hagi omplert tot l'array.
* Els valors introduïts s'han de validar (només accepta nombres reals o "fi")
* i emmagatzemar en un array del tipus adequat.
* S'ha de mostrar la quantitat de dades introduïdes.
* S'han d'imprimir tots els valors introduïts.
*/

public class Act03 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // DECLARAR I CREAR L'ARRAY SENSE INICIALITZAR-LO
        // Reservem 100 posicions de tipus double (nombres reals), de la 0 a la 99.
        // Java les omple totes amb 0.0. No sabem quantes en farà servir l'usuari:
        // pot ser que només n'ompliga 5 i les altres 95 es queden buides.
        double[] nombres = new double[100];

        // Bandera que controla quan hem d'aturar la lectura de dades.
        boolean continuar = true;

        // COMPTADOR DE POSICIONS OCUPADES (array parcialment ocupat)
        // Aquesta variable fa DUES funcions alhora:
        //   1) Indica a QUINA posició s'ha de guardar el pròxim valor.
        //   2) Indica QUANTS valors hem guardat fins ara.
        // Comença a 0 perquè l'array encara està buit i el primer valor va a la posició 0.
        //
        // Diferència important:
        //   - nombres.length -> la MIDA de l'array (sempre 100, no canvia mai)
        //   - posicio        -> quantes posicions estan REALMENT ocupades
        int posicio = 0; // LENGTH PARCIAL DEL ARRAY

        // Aquí guardarem el text que escriga l'usuari quan NO siga un número.
        String text;

        // Compte! hasNextDouble() i nextDouble() fan servir la configuració regional
        // de l'ordinador. En català o castellà, els decimals s'escriuen amb COMA (2,5).
        // Si s'escriu 2.5 (amb punt), NO ho reconeix com a número.
        System.out.println("Introdueix nombres reals (amb coma, ex: 2,5) o \"fi\" per acabar:");

        // Fem servir do-while perquè almenys una vegada cal llegir alguna cosa.
        do {
            // Mirem (sense llegir) si el que ha escrit l'usuari és un número real.
            if(sc.hasNextDouble()){
                // ÉS UN NÚMERO: el guardem a la primera posició lliure.
                nombres[posicio] = sc.nextDouble();
                sc.nextLine(); // neteja el \n que queda al buffer després de nextDouble()

                // Hem ocupat una posició més: incrementem el comptador.
                // Ara posicio apunta a la següent posició lliure.
                posicio++;

                // Comprovem si ja hem omplert TOTES les posicions de l'array.
                // Si posicio arriba a 100, no queda cap lloc lliure:
                // si intentàrem guardar un altre valor, faríem nombres[100],
                // que no existeix -> ArrayIndexOutOfBoundsException.
                // Per això parem ABANS que puga passar.
                if(posicio >= nombres.length){
                    continuar = false;
                }
            } else {
                // NO ÉS UN NÚMERO: llegim tota la línia com a text.
                // (Si no la llegírem, el text erroni es quedaria al buffer
                //  i hasNextDouble() tornaria a dir false eternament -> bucle infinit.)
                text = sc.nextLine();

                // Si l'usuari ha escrit "fi" (en majúscules o minúscules), parem.
                // Els textos (String) es comparen amb equals / equalsIgnoreCase, MAI amb ==.
                if(text.equalsIgnoreCase("fi")){
                    continuar = false;
                } else {
                    // Qualsevol altre text és una dada incorrecta: avisem l'usuari
                    // i NO guardem res (posicio no canvia). El bucle tornarà a demanar.
                    System.out.println("Dada incorrecta, introdueix un nombre real o \"fi\"");
                }
            }
        } while (continuar);

        // QUANTITAT DE DADES INTRODUÏDES
        // No cal cap comptador nou: posicio ja ens diu quantes posicions hem ocupat.
        System.out.println("*****************");
        System.out.println("Has introduït " + posicio + " valors.");

        // RECORREGUT PARCIAL: mostrar només les posicions ocupades
        // La condició és i < posicio, NO i < nombres.length.
        // Si férem servir nombres.length, mostraríem les 100 posicions,
        // i totes les que l'usuari no ha omplert apareixerien com a 0.0.
        for (int i = 0; i < posicio; i++) {
            System.out.println(nombres[i]);
        }
        
        
    }
    
}
