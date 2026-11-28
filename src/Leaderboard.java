public class Leaderboard {

    public static final int LEADERBOARD = 10;

    public static String[] names = new String[LEADERBOARD];
    public static int[] scores = new int[LEADERBOARD];
    public static int entries = 0;

    public static void addScore(String name, int score) {
        if (entries < LEADERBOARD) {
            names[entries] = name;
            scores[entries] = score;
            entries++;
        } else if (score > scores[LEADERBOARD - 1]) {
            names[9] = name;
            scores[9] = score;
        } else {
            return;
        }

      for (int i = 0; i < entries - 1; i++) {
            int bigger = i;
            for (int j = i + 1; j < entries; j++) {
                if (scores[j] > scores[bigger]) {
                    bigger = j;
                }
            }

            int oldScore = scores[i];
            scores[i] = scores[bigger];
            scores[bigger] = oldScore;

            String oldName = names[i];
            names[i] = names[bigger];
            names[bigger] = oldName;
        }

    }

    public static void showLeaderboard(){
        System.out.printf("%10s%n","Leaderboard");

        for (int i = 0; i < entries; i++){
            System.out.println((i + 1) + ". " + names[i] + " -- " + scores[i]);
        }
    }
}
