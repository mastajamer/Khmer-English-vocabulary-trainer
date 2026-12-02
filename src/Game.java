public class Game {
        public static int playGame() {

        System.out.println("Choose a category:");
        System.out.println("1) All");

        for (int i = 0; i < WordBank.categories.length; i++) {
            System.out.println((i + 2) + ") " + WordBank.categories[i]);
        }

        System.out.print("Your choice: ");
        int cat = Console.readInt(1, WordBank.categories.length + 1);

        int[] pool;

        if (cat == 1) {
            pool = WordBank.poolAll();
        } else {
            pool = WordBank.poolFor(WordBank.categories[cat - 2]);
        }

        System.out.print("How many questions? (1-20): ");

        int n = Console.readInt(1, 20);

        System.out.println("Mode:");
        System.out.println("1) Multiple choice");
        System.out.println("2) Type the answer");

        int mode = Console.readInt(1, 2);


        int correct = 0;
        int answered = 0;
        int lives = 3;

        int score = 0;
        int streak = 0;
        int bestStreak = 0;
        int last = -1;

        for (int x = 1; x <= n && lives > 0; x++) {
            System.out.println("\nLives: " + lives);

            int i = Questions.pickWord(pool, last);
            last = i;
            answered++;

            boolean right;

            if (mode == 1) {
                right = askQuestions(i, pool);
            } else {
                right = askTyped(i);
            }

            if (right) {
                correct++;
                streak++;
                if (streak > bestStreak) {
                    bestStreak = streak;
                }

                int points = 10 + 2 * Math.min(streak, 5);
                score += points;

                System.out.println("+" + points + " points (streak: " + streak + ")");

                if (WordBank.wrongCount[i] > 0) {
                        WordBank.wrongCount[i]--;
                    }

            } else {
                lives--;
                streak = 0;
                WordBank.wrongCount[i]++;
            }

        }
        if (lives == 0) {
            System.out.println("\nGame over ! you ran out of lives.");
        }

        double percent = 100.0 * correct / answered;

        System.out.println("\nScore: " + score + " points");
        System.out.println("Correct:" + correct + "/" + answered);
        System.out.printf("Percentage: %.0f%%%n", percent);
        System.out.println("Best streak: " + bestStreak);

        showMistakes(pool);

        return score;
    }


    public static boolean askTyped(int i) {
        System.out.println("\nType the khmer for '" + WordBank.words[i][0] + "':");

        if (Console.readUserInput().replaceAll("\\s+", " ").equalsIgnoreCase(WordBank.words[i][1])) {
            System.out.println("Correct!");
            return true;
        } else {
            System.out.println("Khos hery! answer trov nv nis: " + WordBank.words[i][1]);
            return false;
        }

    }


    public static boolean askQuestions(int random, int[] pool) {
        String[] options = Questions.makeOptions(random, pool);

        System.out.println("\nWhat is '" + WordBank.words[random][0] + "' in Khmer?");

        for (int i = 0; i < 4; i++) {
            System.out.println((i + 1) + ") " + options[i]);
        }
        System.out.print("Your answer (1-4): ");
        int choice = Console.readInt(1, 4);

        if (options[choice - 1].equals(WordBank.words[random][1])) {
            System.out.println("Correct!");
            return true;
        } else {
            System.out.println("Wrong. The answer was " + WordBank.words[random][1]);
            return false;
        }
    }


    public static void showMistakes(int[] pool){
        int[] sortedPool = new int[pool.length];

        for (int i = 0; i < sortedPool.length; i++){
            sortedPool[i] = pool[i];
        }

        for (int i = 0; i < sortedPool.length - 1; i++){
            int bigger = i;
            for (int j = i + 1; j < sortedPool.length; j++){
                if (WordBank.wrongCount[sortedPool[j]] > WordBank.wrongCount[sortedPool[bigger]]){
                    bigger = j;
                }
            }
            int old = sortedPool[i];
            sortedPool[i] = sortedPool[bigger];
            sortedPool[bigger] = old;
        }

        if (WordBank.wrongCount[sortedPool[0]] == 0){
            System.out.println("\nPkae haaa kon jav khang na nung?");
            return;
        }

        System.out.println("\nRevise these words:");

        int display = 0;

        for (int i = 0; i < sortedPool.length && display < 5; i++){
            if (WordBank.wrongCount[sortedPool[i]] > 0){
                System.out.println(WordBank.words[sortedPool[i]][0] + " = " + WordBank.words[sortedPool[i]][1] + "  (missed " + WordBank.wrongCount[sortedPool[i]] + "x)");
                display++;
            }

        }

    }
}
