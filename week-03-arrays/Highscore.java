public class Highscore {
    public static void main(String[] args) {
        int[] punkte = {12, 45, 7, 89, 23};
        int highscore = punkte[0];

        for (int i = 0; i < punkte.length; i++) {
            if (punkte[i] > highscore) {
                highscore = punkte[i];
            }
        }

        System.out.println("Highscore: " + highscore);
    }
}