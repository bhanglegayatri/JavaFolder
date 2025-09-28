package Array;

public class LeftRotateArray {
    public static int[] leftRotateArrBy1(int arr[], int n) {
        int temp = arr[0];
        for (int i = 1; i < n; i++) {
            arr[i-1] = arr[i];
        }

        arr[n-1] = temp;
        return arr;
    }

    public static void print(int[] arr) {
        for (int i : arr) {
            System.out.print(i+" ");
        }
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 7};
        int n = arr.length;

        System.out.println("Before rotation");
        print(arr);
        leftRotateArrBy1(arr, n);
        System.out.println("\nAfter rotation");
        print(arr);
        
    }

}
