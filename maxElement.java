public class maxElement {
    public static int largest(int arr[],int index){
        if (index==arr.length-1) {
            return arr[index];
        }
        int max=largest(arr, index+1);
        if (arr[index]>max) {
            return arr[index];
            
        }return max;
    }
    public static void main(String[] args) {
        int arr[]={45,68,23,36,98,456};
      largest(arr, 0);
      System.out.println(largest(arr, 0));
    }
}