package pkg13_a00_arrays0;

import java.util.Scanner;

/*
* EXERCICI 6
* Objectius:
*   - Cerca en un array: Recorregut total
*
* Partint del programa realitzat a l'exercici 1, afegiu-li la següent funcionalitat:
* Cercar i imprimir l'edat més gran introduïda.
*/

public class Act06 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Array de 10 enters, creat sense inicialitzar (Java posa 0 a totes les posicions).
        int edats[] = new int[10];

        // edat       -> on guardem l'edat llegida abans de validar-la
        // edadMaxima -> on guardarem el resultat de la cerca
        int edat, edadMaxima;

        // Bandera del bucle de validació (true = encara no tenim una edat vàlida).
        boolean continuar = true;

        // 1) OMPLIR L'ARRAY (igual que a l'exercici 1)
        // El for es repeteix 10 vegades: la i indica la posició que estem omplint.
        // La i NO avança fins que el do-while acaba, és a dir, fins que l'edat és vàlida.
        for (int i = 0; i < edats.length; i++) {
            // Bucle de validació: es repeteix fins que l'edat siga correcta.
            do {
                System.out.print("Dis-me l'edat " + (i + 1) + ": ");
                if (sc.hasNextInt()) {
                    edat = sc.nextInt();
                    if (edat > 0 && edat < 150) {
                        // Edat correcta: la guardem a la posició i.
                        edats[i] = edat;
                        continuar = false; // eixim del do-while
                    } else {
                        System.out.println("Error. Introdueix un nombre entre 1 i 149! ");
                    }
                } else {
                    System.out.println("Error. Introdueix un enter! ");
                }
                sc.nextLine(); // neteja el buffer
            } while (continuar);

            // Tornem a posar la bandera a true per a la següent edat.
            continuar = true;
        }

        // 2) CERCA DEL VALOR MÀXIM (recorregut total)
        // Idea: suposem que la primera edat és la més gran i, després,
        // la comparem amb TOTES les altres. Cada vegada que en trobem
        // una de més gran, la convertim en la nova "més gran".
        //
        // Per què agafem edats[0] i no posem edadMaxima = 0?
        // Perquè així el valor inicial és sempre una edat REAL de l'array.
        // (Amb 0 també funcionaria aquí, però si un dia busquem el màxim
        //  de valors negatius, començar amb 0 donaria un resultat incorrecte.)
        edadMaxima = edats[0]; // SUPOSEM QUE LA PRIMERA EDAT ÉS LA MÀXIMA

        // Comencem a i = 1 perquè la posició 0 ja la tenim a edadMaxima:
        // no cal comparar-la amb ella mateixa.
        // És un RECORREGUT TOTAL: no podem parar abans d'arribar al final,
        // perquè l'edat més gran podria estar en l'última posició.
        for (int i = 1; i < edats.length; i++) {
            // Si l'edat actual és més gran que la màxima que portem fins ara...
            if(edadMaxima < edats[i]){
                // ...passa a ser la nova màxima.
                edadMaxima = edats[i];
            }
        }

        // Mostrem totes les edats introduïdes (com a l'exercici 1)
        // perquè es puga comprovar que el resultat és correcte.
        System.out.println("\n* Edats dels actors *");
        for (int i = 0; i < edats.length; i++) {
            System.out.println("Actor " + (i + 1) + ": " + edats[i] + " anys");
        }

        System.out.println("\nL'edat màxima és: " + edadMaxima + " anys");
        
        
    }
    
}
