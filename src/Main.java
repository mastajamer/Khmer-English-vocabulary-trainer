public class Main {

    public static void main(String[] args) {

        Leaderboard.load();

        String again;

        do {
            int score = Game.playGame();

            System.out.println("\nYour name: ");

            String name = Console.readUserInput();
            Leaderboard.addScore(name, score);
            Leaderboard.showLeaderboard();

            System.out.println("\nPlay again? (y/n): ");
            again = Console.readUserInput();
        } while (again.equalsIgnoreCase("y"));

        System.out.println("Orkun!");
    }
}
