package pkg12_a08_buclesanidats;

public class Act3 {

    public static void main(String[] args) {
        
        int columnaTriada = 3; // 1 -> 3
        int dimensio = 3;

        for (int i = 1; i <= dimensio; i++) {
            System.out.print("|");

            for (int j = 1; j <= dimensio; j++) {
                if (columnaTriada == j) {
                    System.out.print(i + "|");
                } else {
                    System.out.print("X|");
                }
            }

            System.out.println("");
        }
        
    }
    
}
