public class Questions {

    public static String[] makeOptions(int correctIndex) {
        String[] options = new String[4];

        int slot = (int) (Math.random() * 4);
        options[slot] = WordBank.words[correctIndex][1];

        for (int i = 0; i < options.length; i++){
            if (i == slot) {
                continue;
            }
            String leftOptions;

            do {
                int r = (int) (Math.random() * WordBank.words.length);
                leftOptions = WordBank.words[r][1];
            } while (alreadyIn(options, leftOptions));
              options[i] = leftOptions;
        }
        return options;
    }

    public static boolean alreadyIn(String[] array, String s){
        for (int i = 0; i < array.length; i++){
            if (s.equals(array[i])){
                return true;
            }
        }
        return false;
    }
}
