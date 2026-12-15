package _09_metodes;

public class MisMetodos {
    
    public static int miMetodo(String nom, int any) {
        if (nom.length() > 4 && any >= 18) {
            System.out.println("Hola " + nom + "!");
        } else {
            System.out.println("Ponte un nombre mas largo!");
        }
        any *= 2;
        
        return any;
    }
    
    public static String saludar(String nom){
        return "Hola " + nom + "!";
    }
    
}
