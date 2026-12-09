package pkg13_a00_arrays0;

import java.util.Scanner;

/*
 * EXERCICI 7
 * Objectius:
 *   - Cerca en un array: Recorregut total
 *
 * Partint del programa realitzat a l'exercici 1, afegiu-li la següent funcionalitat:
 * Calcular quantes persones són majors d'edat i imprimir el resultat.
 */
public class Act07 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Array de 10 enters, creat sense inicialitzar (Java posa 0 a totes les posicions).
        int edats[] = new int[10];

        // edat          -> on guardem l'edat llegida abans de validar-la
        // totalPersones -> COMPTADOR de persones majors d'edat.
        //                  Ha de començar a 0: encara no n'hem comptat cap.
        int edat, totalPersones = 0;

        // Bandera del bucle de validació (true = encara no tenim una edat vàlida).
        boolean continuar = true;

        // 1) OMPLIR L'ARRAY (igual que a l'exercici 1)
        // La i indica la posició que estem omplint.
        // La i NO avança fins que el do-while acaba, és a dir, fins que l'edat és vàlida.
        for (int i = 0; i < edats.length; i++) {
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

        // 2) COMPTAR ELS MAJORS D'EDAT (recorregut total)
        // Hem de mirar TOTES les posicions: qualsevol de les 10 persones
        // podria ser major d'edat, així que no podem parar abans del final.
        // Cada vegada que trobem una edat de 18 o més, sumem 1 al comptador.
        // Atenció: >= 18 (amb 18 anys ja s'és major d'edat). Amb > 18 ens deixaríem
        // les persones que tenen exactament 18 anys.
        for (int i = 0; i < edats.length; i++) {
            if(edats[i] >= 18){
                totalPersones++;
            }
        }

        // 3) MOSTRAR LES DADES I EL RESULTAT
        // Primer mostrem totes les edats (com a l'exercici 1) perquè es puga
        // comprovar a ull que el resultat del comptador és correcte.
        System.out.println("\n* Edats dels actors *");
        for (int i = 0; i < edats.length; i++) {
            System.out.println("Actor " + (i + 1) + ": " + edats[i] + " anys");
        }

        System.out.println("\nTotal persones majors d'edat: " + totalPersones);
    }
    
}