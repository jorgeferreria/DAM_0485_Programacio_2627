package _09_metodes;

import static _09_metodes.MisMetodos.miMetodo;
import static _09_metodes.MisMetodos.saludar;

public class _09_metodes {

    public static void main(String[] args) {

        
        String nom = "Andres";
        int any = 18;
        miMetodo(nom, any);
        // codigo
        nom = "Maria";
        any = 33;
        miMetodo(nom, any);
        // codigo
        nom = "Pepe";
        any = 6;
        miMetodo(nom, any);
        // codigo
        nom = "Alicia";
        any = 9;
        miMetodo(nom, any);
        // codigo
        nom = "Gema";
        any = 23;
        any = miMetodo(nom, any);
        
        System.out.println(any);
        
        System.out.println(saludar(nom));
    }
    
    

}
