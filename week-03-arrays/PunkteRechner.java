public class PunkteRechner {
    public static void main(String[] args) {
        int[] punkte = {10, 25, 15, 30};
        int summe = 0;

        for (int i = 0; i < punkte.length; i++) {
            summe = summe + punkte[i];
        }

        System.out.println("Gesamtpunkte: " + summe);
    }
}
