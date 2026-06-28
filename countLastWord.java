public class countLastWord {
    public static void main(String[] args) {
        String str = "i want to end this suffering ";
        int count = 0;

        for (int i = str.length() - 1; i >= 0; i--) {
            if (count == 0 && str.charAt(i) == ' ') {
                continue;
            } else if (str.charAt(i) != ' ') {
                count++;
            } else {
                break;
            }
        }

        System.out.println(count);
    }
}