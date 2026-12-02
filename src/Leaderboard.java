import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;
import java.io.IOException;
import java.io.FileWriter;
import java.util.Scanner;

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
            names[LEADERBOARD - 1] = name;
            scores[LEADERBOARD - 1] = score;
        } else {
            return;
        }

      for (int i = 0; i < entries - 1; i++) {
            int bigger = i; for (int j = i + 1; j < entries; j++) {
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
      save();

    }

    public static void showLeaderboard(){
        System.out.printf("%-10s %s%n", " ","Leaderboard");

        for (int i = 0; i < entries; i++){
            System.out.println((i + 1) + ". " + names[i] + " -- " + scores[i]);
        }
    }

    public static final String FILE = "leaderboard.txt";

    public static void load(){
        File f = new File(FILE);
        if (!f.exists()){
            return;
        }

        try (Scanner in = new Scanner(f)){
            while (in.hasNextLine() && entries < 10){
                String line = in.nextLine();
                int comma = line.lastIndexOf(',');
                if (comma < 0) {
                    continue;
                }
                try{
                    names[entries] = line.substring(0, comma);
                    scores[entries] = Integer.parseInt(line.substring(comma + 1).trim());
                    entries++;
                } catch (NumberFormatException e) {

                }
            }
        } catch (IOException e) {
            System.out.println("could not read the leaderboard file.");
        }
    }

        public static void save(){
            try(PrintWriter out = new PrintWriter(new FileWriter(FILE))){
                for (int i = 0; i < entries; i++){
                    out.println(names[i] + ","+ scores[i]);
                }
                }
                catch (java.io.IOException e){
                    System.out.println("could not bring the leaderboard");
            }

        }
}
