public class palindrome {
    public static void main(String[] args) {
//         String str = "madam";
//         int left = 0;
//         int right = (str.length() - 1);

//         while (left < right) {
//             if (str.charAt(left) != str.charAt(right)) {
//                 System.out.println("not a palindrome ");

//             }
//             left++;
//             right--;
//         }
//         System.out.println("palindrome ");
//     }
// }
        String str = "madam";
        int left = 0;
        int right = (str.length() - 1);
        boolean palindrome=true;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
               palindrome=false;
               break;
            } 
            left++;
            right--;
        }if (palindrome==true) {
            System.out.println("palindrome");
        }else{
            System.out.println("not a palindrome ");
        }
        
    }
}