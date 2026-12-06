import java.util.Scanner;

public class AltersCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

                System.out.print("Wie alt bist du? ");
        int alter = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Woher kommst du? ");
        String herkunft = scanner.nextLine();

        System.out.print("Welche Haarfarbe hast du? ");
        String haarFarbe = scanner.nextLine();

        System.out.print("Welche Augenfarbe hast du? ");
        String augenFarbe = scanner.nextLine();

        System.out.print("Welches Geschlecht hast du? ");
        String geschlecht = scanner.nextLine();

        System.out.println("\n--- Dein Steckbrief ---");
        System.out.println("Alter: " + alter);
        System.out.println("Herkunft: " + herkunft);
        System.out.println("Haarfarbe: " + haarFarbe);
        System.out.println("Augenfarbe: " + augenFarbe);
        System.out.println("Geschlecht: " + geschlecht);
        if (alter >= 18) {
            System.out.println("Status: Du bist volljährig.");
        } else if (alter >= 14) {
            System.out.println("Status: Du bist Jugendlicher (noch " + (18 - alter) + " Jahre bis 18).");
        } else {
            System.out.println("Status: Du bist ein Kind (noch " + (18 - alter) + " Jahre bis 18).");
        }
        scanner.close();
    }
}
