public class Main {

    public static void main(String[] args){
        for (int round = 0; round < 20; round++){
            int random = (int) (Math.random() * WordBank.words.length);
            String[] options = Questions.makeOptions(random);
            System.out.println("What is '" + WordBank.words[random][0] + "' in Khmer?");

            for (int i = 0; i < 4; i++){
                System.out.println((i + 1) + ") " + options[i]);
            }
            System.out.println("    (answer: " + WordBank.words[random][1] + ")\n");
        }
    }
}