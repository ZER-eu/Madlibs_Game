import java.util.Scanner;

public class Mad_Libs_Game {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        String adj1;
        String naun1;
        String adj2;
        String verb;
        String adj3;

        System.out.print("Enter an Adjective: ");
        adj1 = scanner.nextLine();
        System.out.print("Enter an Naun: ");
        naun1 = scanner.nextLine();
        System.out.print("Enter an Adjective: ");
        adj2 = scanner.nextLine();
        System.out.print("Enter an verb end with -ing: ");
        verb = scanner.nextLine();
        System.out.print("Enter an adjective: ");
        adj3 = scanner.nextLine();

        System.out.println("Today I went to a " + adj1 + " zoo");
        System.out.println("In an exhibit, I saw a " + naun1 + ".");
        System.out.println(naun1 + " was " + adj2 + " and " + verb + "!");
        System.out.println("I was " + adj3 + "!");

        scanner.close();
    }
}
