package pkg13_a00_arrays0;

import java.util.Scanner;

/*
* EXERCICI 5
* Partint del programa realitzat a l'exercici 4, afegiu-li la següent funcionalitat:
* S'ha de mostrar un menú on l'usuari ha de poder triar entre modificar
* una temperatura o sortir.
* El programa no finalitzarà fins que s'hagi escollit l'opció de sortir.
*/

public class Act05 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Array inicialitzat explícitament amb les 12 temperatures (igual que a l'exercici 2).
        double temperatures[]
                = {2.5, 7.5, 9.65, 15.05, 19.25, 24.9, 29.0, 27.5, 22.0, 17, 11.2, 9.2};

        // Constants amb els límits per validar el mes i la temperatura.
        final int MES_MIN = 1, MES_MAX = 12, TEMP_MIN = -100, TEMP_MAX = 100;

        // DUES BANDERES, cadascuna amb una sola funció:
        //   sortir         -> controla el bucle del MENÚ.
        //                     false = l'usuari encara no ha triat "sortir".
        //   pendentValidar -> controla els bucles de VALIDACIÓ (mes i temperatura).
        //                     true = encara no tenim una dada vàlida.
        // Si féssim servir una sola bandera per a tot, en acabar una validació
        // la deixaríem a false i el menú s'acabaria sense que l'usuari ho haja demanat.
        boolean sortir = false;
        boolean pendentValidar = true;

        int mes = 0;
        double temp = 0;

        // Aquí guardarem l'opció del menú que escriga l'usuari.
        String opcio = "";

        // BUCLE DEL MENÚ: es repeteix MENTRE NO (!) s'haja triat sortir.
        // Fem servir do-while perquè el menú s'ha de mostrar almenys una vegada.
        do {

            System.out.print("\nTria una opció:"
                    + "\n- Continuar (modificar una temperatura)"
                    + "\n- Sortir"
                    + "\n> ");

            // Llegim tota la línia i la passem a minúscules amb toLowerCase().
            // Així és igual si l'usuari escriu "Sortir", "SORTIR" o "sortir":
            // sempre la compararem com a "sortir".
            opcio = sc.nextLine().toLowerCase();

            // switch amb String: compara el text de opcio amb cada case.
            switch (opcio) {

                // OPCIÓ 1: MODIFICAR UNA TEMPERATURA (és el codi de l'exercici 4)
                case "continuar":

                    // Abans de cada validació, posem la bandera a true
                    // per assegurar-nos que entrarem al bucle.
                    pendentValidar = true;
                    do {
                        System.out.print("Dis-me el mes a modificar (1 -> 12): ");
                        if (sc.hasNextInt()) {
                            mes = sc.nextInt();
                            if (mes >= MES_MIN && mes <= MES_MAX) {
                                pendentValidar = false; // mes correcte -> eixim d'aquest bucle
                            } else {
                                System.out.println("Error. Introdueix un nombre entre 1 i 12! ");
                            }
                        } else {
                            System.out.println("Error. Introdueix un enter! ");
                        }
                        // Neteja el buffer. MOLT IMPORTANT aquí: si quedara el \n,
                        // el següent sc.nextLine() del menú el llegiria com si l'usuari
                        // haguera escrit una opció buida -> "Opció no vàlida!".
                        sc.nextLine();
                    } while (pendentValidar);

                    // Tornem a true per a la validació de la temperatura.
                    pendentValidar = true;
                    do {
                        System.out.print("Dis-me la nova temperatura (-100 -> 100): ");
                        if (sc.hasNextDouble()) {
                            temp = sc.nextDouble();
                            if (temp >= TEMP_MIN && temp <= TEMP_MAX) {
                                pendentValidar = false; // temperatura correcta -> eixim
                            } else {
                                System.out.println("Error. Introdueix un nombre entre -100 i 100! ");
                            }
                        } else {
                            System.out.println("Error. Introdueix un nombre real (ex: 12,5)! ");
                        }
                        sc.nextLine(); // neteja el buffer
                    } while (pendentValidar);

                    // MANIPULAR L'ARRAY: mes 1..12 -> posició 0..11 (per això mes - 1).
                    temperatures[mes - 1] = temp;
                    System.out.println("Temperatura modificada!");

                    // No toquem sortir (continua a false): el menú es tornarà a mostrar.
                    break; // eixim del switch (no del bucle del menú)

                // OPCIÓ 2: SORTIR
                case "sortir":
                    // Posem sortir a true: el bucle del menú acabarà.
                    sortir = true;
                    break;

                // QUALSEVOL ALTRA COSA: opció incorrecta
                default:
                    // No toquem sortir (continua a false): el menú es tornarà a mostrar.
                    System.out.println("Opció no vàlida!");
                    break;
            }

        } while (!sortir);

        // Quan l'usuari ha triat "sortir", mostrem totes les temperatures
        // amb les modificacions fetes (format de l'exercici 2).
        // printf: %d -> enter (mes), %.2f -> real amb 2 decimals, %n -> salt de línia.
        System.out.println("\n* Temperatures actualitzades *");
        for (int i = 0; i < temperatures.length; i++) {
            System.out.printf("temperatures[%d] = %.2f%n", i + 1, temperatures[i]);
        }
        
        
    }
    
}
