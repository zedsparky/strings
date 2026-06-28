// public class sum {
//     public static int add(int arr[],int index){
//         if (index==0) {
//             return 0;
//         }
//         return(arr[index]+add(arr, index+1));
//     }
// }
public class sum {

    public static int add(int arr[], int index) {

        if (index == arr.length) {
            return 0;
        }

        return arr[index] + add(arr, index + 1);
    }

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40};

        System.out.println(add(arr, 0));
    }
}