public class countWordsInSentence {
    public static void main(String[] args) {
        String str="i am destroyar of the worl";
        int count=0;
        for (int i = 0; i < str.length(); i++) {
   if(Character.isAlphabetic(str.charAt(i)) && (i == 0 || str.charAt(i-1) == ' '))          
          count++;
            }        System.out.println(count);

        }
    }

