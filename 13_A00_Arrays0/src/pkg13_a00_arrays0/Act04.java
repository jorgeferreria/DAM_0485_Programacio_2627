package pkg13_a00_arrays0;

import java.util.Scanner;

/*
* EXERCICI 4
* Objectius:
*   - Manipular dades d'un array
*   - Array totalment ocupat
*
* Partint del programa realitzat a l'exercici 2, afegiu-li la següent funcionalitat:
* El programa ha de permetre modificar la temperatura d'un mes determinat:
* Ha de demanar el número del mes i el valor de la nova temperatura.
* S'haurà de fer la modificació a l'array en la posició corresponent al mes indicat.
* S'han de mostrar totes les temperatures (actualitzades) amb el format de l'exercici 2.
*/

public class Act04 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Array inicialitzat explícitament amb les 12 temperatures (igual que a l'exercici 2).
        // Totes les posicions tenen valor -> array totalment ocupat.
        double temperatures[]
                = {2.5, 7.5, 9.65, 15.05, 19.25, 24.9, 29.0, 27.5, 22.0, 17, 11.2, 9.2};

        // CONSTANTS (final): valors que no canviaran mai durant el programa.
        // Per convenció s'escriuen en MAJÚSCULES.
        // Avantatge: si volem canviar un límit, només ho fem en un lloc,
        // i el codi s'entén millor (MES_MAX diu més que un 12 solt).
        final int MES_MIN = 1, MES_MAX = 12, TEMP_MIN = -100, TEMP_MAX = 100;

        // Bandera per als bucles de validació (true = encara no tenim una dada vàlida).
        boolean continuar = true;

        // Variables on guardarem les dades que introduïsca l'usuari.
        // Les inicialitzem a 0 perquè Java no ens deixa fer servir
        // una variable local que pot no tenir valor.
        int mes = 0;
        double temp = 0;

        // 1) DEMANAR EL MES I VALIDAR-LO
        // Repetim fins que l'usuari escriga un enter entre 1 i 12.
        do {
            System.out.print("Dis-me el mes a modificar (1 -> 12): ");
            if (sc.hasNextInt()) {
                // És un enter: el llegim.
                mes = sc.nextInt();
                // Comprovem que estiga dins del rang de mesos vàlids.
                if (mes >= MES_MIN && mes <= MES_MAX) {
                    continuar = false; // dada correcta -> eixim del bucle
                } else {
                    System.out.println("Error. Introdueix un nombre entre 1 i 12! ");
                }
            } else {
                System.out.println("Error. Introdueix un enter! ");
            }
            sc.nextLine(); // neteja el buffer (la dada errònia i/o el \n)
        } while (continuar);

        // Tornem a posar la bandera a true per poder reutilitzar-la al següent bucle.
        // Si no ho férem, el segon do-while només s'executaria una vegada
        // encara que la temperatura fóra incorrecta.
        continuar = true;

        // 2) DEMANAR LA NOVA TEMPERATURA I VALIDAR-LA
        // Mateixa estructura que abans, però ara llegim un double (nombre real).
        // Recordeu: en un ordinador en català o castellà, els decimals van amb COMA (12,5).
        do {
            System.out.print("Dis-me la nova temperatura (-100 -> 100): ");
            if (sc.hasNextDouble()) {
                temp = sc.nextDouble();
                if (temp >= TEMP_MIN && temp <= TEMP_MAX) {
                    continuar = false; // dada correcta -> eixim del bucle
                } else {
                    System.out.println("Error. Introdueix un nombre entre -100 i 100! ");
                }
            } else {
                System.out.println("Error. Introdueix un nombre real (ex: 12,5)! ");
            }
            sc.nextLine(); // neteja el buffer
        } while (continuar);

        // 3) MANIPULAR LES DADES DE L'ARRAY: modificar una posició
        // L'usuari pensa en mesos de l'1 al 12, però l'array té posicions de la 0 a la 11.
        // Per això restem 1:  mes 1 -> posició 0,  mes 12 -> posició 11.
        // Si posàrem temperatures[mes] directament:
        //   - modificaríem el mes equivocat (el següent), i
        //   - amb el mes 12 accediríem a temperatures[12], que no existeix
        //     -> ArrayIndexOutOfBoundsException.
        // Com que abans hem validat que mes està entre 1 i 12, mes - 1 sempre
        // estarà entre 0 i 11: és segur accedir a l'array.
        // El valor antic d'aquesta posició es perd: queda substituït pel nou.
        temperatures[mes - 1] = temp;

        // 4) MOSTRAR TOTES LES TEMPERATURES ACTUALITZADES (format de l'exercici 2)
        // Recorregut total de l'array amb length.
        // printf: %d -> enter (mes), %.2f -> real amb 2 decimals, %n -> salt de línia.
        System.out.println("\n* Temperatures actualitzades *");
        for (int i = 0; i < temperatures.length; i++) {
            System.out.printf("temperatures[%d] = %.2f%n", i + 1, temperatures[i]);
        }
        
        
    }
    
}
