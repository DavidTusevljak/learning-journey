import java.util.Scanner;

public class Quiz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Wie geht's dir denn heute so? ");
        String antwort = scanner.nextLine();

        if (antwort.equalsIgnoreCase("gut")) {
            System.out.println("Das freut mich!");
        } else {
            System.out.println("Hoffentlich wird dein Tag noch besser!");
        }
        scanner.close();
    }
}
