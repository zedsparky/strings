/*
Problem:
Count the total number of vowels in a string.

Example:

Input:
"Arush"

Output:
2

Explanation:
A, u are vowels.
*/
public class vowel {
    public static void main(String[] args) {
        String str="arush";
        int count=0;

        for (int i = 0; i < str.length(); i++) {
                    char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
                count++;
            }
        }System.out.println(count);
    }
}
