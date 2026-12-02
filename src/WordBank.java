public class WordBank {
         static String[][] words = {
                 {"hello", "soursdey", "phrases"},
                 {"thank you", "orkoun", "phrases"},
                 {"goodbye", "lea hery", "phrases"},
                 {"sorry", "somtus", "phrases"},
                 {"please", "som", "phrases"},
                 {"yes", "bart", "phrases"},
                 {"no", "te", "phrases"},
                 {"good", "laor", "phrases"},
                 {"friend", "mit", "phrases"},
                 {"help", "chuoy", "phrases"},
                 {"name", "chmuoh", "phrases"},
                 {"beautiful", "sart", "phrases"},
                 {"understand", "yul", "phrases"},
                 {"how are you", "sok sabay te", "phrases"},
                 // food
                 {"water", "terk", "food"},
                 {"rice", "bay", "food"},
                 {"fish", "trei", "food"},
                 {"banana", "jek", "food"},
                 {"egg", "pong moan", "food"},
                 {"pork", "sach chrouk", "food"},
                 {"beef", "sach go", "food"},
                 {"soup", "sup", "food"},
                 {"noodles", "mee", "food"},
                 {"sugar", "skor"   , "food"},
                 {"salt", "ombel", "food"},
                 {"coconut", "doung", "food"},
                 {"mango", "svay", "food"},
                 {"tea", "tae", "food"},
                 // animals
                 {"dog", "chkae", "animals"},
                 {"cat", "chmar", "animals"},
                 {"buffalo", "krobei", "animals"},
                 {"elephant", "domrei", "animals"},
                 {"bird", "sat", "animals"},
                 {"pig", "chrouk", "animals"},
                 {"cow", "ko", "animals"},
                 {"horse", "ses", "animals"},
                 {"snake", "pus", "animals"},
                 {"monkey", "sva", "animals"},
                 {"tiger", "kla", "animals"},
                 {"duck", "tea", "animals"},
                 {"mouse", "kondol", "animals"},
                 {"rabbit", "tonsay", "animals"}
         };

         public static String[] categories = {"phrases", "food", "animals"};

         public static int[] wrongCount = new int[words.length];

    public static int[] poolFor(String category){
        int count = 0;

        for (int i = 0; i < words.length; i++){
            if (words[i][2].equals(category)){
                count++;
            }
        }
        int[] pool = new int[count];
        int p = 0;

        for (int i = 0; i < words.length; i++){
            if (words[i][2].equals(category)){
                pool[p] = i;
                p++;
            }
        }
        return pool;
    }

    public static int[] poolAll(){
        int[] pool = new int[words.length];
        for (int i = 0; i < pool.length; i++){
            pool[i] = i;
        }
        return pool;
    }
}
