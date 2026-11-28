import java.util.Scanner;

public class Console {
    public static Scanner userInput = new Scanner(System.in);

    public static String readUserInput(){
        return userInput.nextLine().trim();
    }

    public static int readInt(int min, int max){
        while (true){
            String line = readUserInput();
            try {
                int n = Integer.parseInt(line);
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e){
                System.out.print("Please enter valid integers, no string is accepted");
                continue;
            }
            System.out.print("Enter a number from " + min + " to " + max + ": ");
        }
    }
}
