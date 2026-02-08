import java.util.*;

public class Merge_Sort {

    public static void mergeSort(int[] arr, int low, int high) {
        if(low >= high) {
            return;
        }

        int mid = (low + high) / 2;

        mergeSort(arr, low, mid);
        mergeSort(arr, mid+1, high);
        Merge(arr, low, mid, high);
    }

    public static void Merge(int[] arr, int low, int mid, int high) {
        int left = low;
        int right = mid+1;

        List<Integer> temp = new ArrayList<>();

        while(left <= mid && right <= high) {
            if(arr[left] <= arr[right]) {
                temp.add(arr[left++]);
            }
            else {
                temp.add(arr[right++]);
            }
        }

        while(left <= mid) {
            temp.add(arr[left++]);
        }

        while(right <= high) {
            temp.add(arr[right++]);
        }

        for(int i=low; i<=high; i++) {
            arr[i] = temp.get(i-low);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the no. of terms: ");
        int n = sc.nextInt();

        System.out.println("Enter the array elements: ");
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        mergeSort(arr, 0, n - 1);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
