public class Questions {

    public static String[] makeOptions(int correctIndex, int[] pool) {
        String[] options = new String[4];

        int slot = (int) (Math.random() * 4);
        options[slot] = WordBank.words[correctIndex][1];

        for (int i = 0; i < options.length; i++){
            if (i == slot) {
                continue;
            }
            String leftOptions;

            do {
                int r = (int) (Math.random() * pool.length);
                leftOptions = WordBank.words[pool[r]][1];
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



public static int pickWord(int[] pool, int last) {
    int i;

    do {
        int total = 0;

        for (int j = 0; j < pool.length; j++) {
            total += 1 + 2 * (WordBank.wrongCount[pool[j]]);
        }

        int roll = (int) (Math.random() * total);
        i = pool[0];

        for (int j = 0; j < pool.length; j++) {
            roll -= 1 + 2 * WordBank.wrongCount[pool[j]];
            if (roll < 0) {
                i = pool[j];
                break;
            }
        }

    } while (i == last);

    return i;

}
}
