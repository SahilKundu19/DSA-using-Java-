import java.util.*;

public class Recursive_Bubble_Sort {

    public static void bubbleSort(int[] arr, int n) {
        if(n == 1) return;

        boolean didswap = false;

        for(int j=0; j<=n-2; j++) {
            if(arr[j] > arr[j+1]) {
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
                didswap = true;
            }
        }

        if(!didswap) return;

        bubbleSort(arr, n-1);
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the no. of terms: ");
        int n = sc.nextInt();

        System.out.println("Enter the array elements: ");
        int[] arr = new int[n];
        for(int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        bubbleSort(arr, n);
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
