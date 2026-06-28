public class count_digit_in_a_string {
    public static void main(String[] args) {
        String str = "123sdfhg45645dtgh2sd3f5450";
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            // if (Character.isDigit(str.charAt(i))) {
            // count++;
            char ch = str.charAt(i);
            if (ch >= '0' && ch <= '9') {
                count++;
            }
        }
        System.out.println(count);
    }

}
