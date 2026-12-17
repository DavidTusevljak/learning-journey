import java.util.Random;
import java.util.Scanner;

public class ZahlenRaten {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int geheimzahl = random.nextInt(100) + 1;

             int tipp = 0;

     while (tipp != geheimzahl) {
         System.out.print("Rate eine Zahl (1-100): ");
         tipp = scanner.nextInt();

         if (tipp < geheimzahl) {
             System.out.println("Zu niedrig!");
         } else if (tipp > geheimzahl) {
             System.out.println("Zu hoch!");
         } else {
             System.out.println("Richtig!");
         }
     }
        scanner.close();
    }
}
