public class frequency {
    public static void main(String[] args) {
        int freq=0;
        char target='m';
        String str="programming";
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i)==target) {
                freq++;
            }
        }
        System.out.println(freq);
    }
}
