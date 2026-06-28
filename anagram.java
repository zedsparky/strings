
public class anagram {
    public static void main(String[] args) {

        String str1 = "abc";
        String str2 = "bca";
        if (str1.length() != str2.length()) {
            System.out.println("not a anagrm");
        }
        int frequency[] = new int[26];

        for (int i = 0; i < str1.length(); i++) {
            frequency[str1.charAt(i) - 'a']++;
            frequency[str2.charAt(i) - 'a']--;
        }
        for (int i = 0; i < frequency.length; i++) {
            for (int count : frequency) {
                if (count != 0) {
                  System.out.println("not a anagram");
                  return;
                }
            }  
        } System.out.println("anagram");
       
    }
}
