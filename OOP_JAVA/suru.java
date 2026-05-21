import java.util.Scanner;

public class suru {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Naam likhoo: ");
        String naam = sc.nextLine();
        
        System.out.print("Boyos likhoo: ");
        int boyos = sc.nextInt();
        
        System.out.println("Hello, " + naam + "!");
        System.out.println("Tomar boyos: " + boyos);
        
        sc.close();
    }
}