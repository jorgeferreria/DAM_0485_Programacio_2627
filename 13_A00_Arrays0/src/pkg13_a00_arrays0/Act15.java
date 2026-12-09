package pkg13_a00_arrays0;

/*
 * REPTE - EXERCICI 15
 * Objectius:
 *   - Disminuir la mida d'un array
 *   - Fer una còpia d'un array en un altre
 *   - Canviar el nom d'un array
 *
 * valors: 369, -6, 0, 15, -8965, 478, 654, 58, -25, 32, 0, 9, -8, 17, 371, 414, -930
 * Fer un programa que inicialitzi un array amb els valors anteriors
 * i tingui la següent funcionalitat:
 * Redimensionar l'array anterior, disminuint la seva mida en 3 posicions.
 * Imprimir les dades de l'array després de redimensionar-lo.
 */
public class Act15 {

    public static void main(String[] args) {
        // Array original, inicialitzat explícitament (17 valors).
        int valors[] = {369, -6, 0, 15, -8965, 478, 654, 58, -25, 32, 0, 9, -8, 17, 371, 414, -930};

        // Quantes posicions volem llevar.
        final int REDUCCIO = 3;

        // Igual que a l'exercici 14: un array NO pot canviar de mida.
        // Per "fer-lo més xicotet" creem un array nou més xicotet,
        // hi copiem les dades que caben i fem que valors apunte al nou.

        System.out.println("* Array original (" + valors.length + " posicions) *");
        for (int i = 0; i < valors.length; i++) {
            System.out.println((i + 1) + ": " + valors[i]);
        }

        // 1) CREAR UN ARRAY NOU MÉS XICOTET
        // Mida = 17 - 3 = 14 posicions.
        int nouValors[] = new int[valors.length - REDUCCIO];

        // 2) FER UNA CÒPIA D'UN ARRAY EN UN ALTRE (element a element)
        // ATENCIÓ! Ara és al revés que a l'exercici 14: l'array NOU és el XICOTET.
        // La condició ha de ser i < nouValors.length (14), NO i < valors.length (17):
        // si arribàrem a 17, faríem nouValors[14], que no existeix
        // -> ArrayIndexOutOfBoundsException.
        // Regla general: quan copiem, el bucle ha d'arribar fins a la mida
        // de l'array MÉS XICOTET dels dos.
        for (int i = 0; i < nouValors.length; i++) {
            nouValors[i] = valors[i];
        }
        // Els 3 últims valors de l'original (371, 414 i -930) NO es copien:
        // no hi caben. En reduir un array, sempre es perden dades.

        // 3) CANVIAR EL NOM D'UN ARRAY
        // valors passa a apuntar a l'array nou de 14 posicions.
        // valors i nouValors apunten ara a les MATEIXES dades.
        // L'array antic de 17 posicions (i els 3 valors que no hem copiat)
        // es perd: Java l'elimina automàticament de la memòria.
        valors = nouValors;

        // 4) IMPRIMIR L'ARRAY DESPRÉS DE REDIMENSIONAR-LO
        // valors.length ara val 14.
        System.out.println("\n* Array redimensionat (" + valors.length + " posicions) *");
        for (int i = 0; i < valors.length; i++) {
            System.out.println((i + 1) + ": " + valors[i]);
        }
    }
}