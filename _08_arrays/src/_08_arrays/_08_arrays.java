package _08_arrays;

public class _08_arrays {

    public static void main(String[] args) {

        int[] notes = {7, 5, 9, 6, 8, 4, 10};
        int suma = 0, mitjana = 0;

        for (int i = 0; i < notes.length; i++) {
            suma = suma + notes[i];
        }
        
        mitjana = suma / notes.length;
        
        System.out.println("Suma total: " + suma);
        System.out.println("Mitjana total: " + mitjana);

    }

}
