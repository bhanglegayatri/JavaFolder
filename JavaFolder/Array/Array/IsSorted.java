package Array;

public class IsSorted {

    private static boolean isArraySorted (int arr[], int n) {
        for (int i = 0; i < n-1; i++) {
            if(arr[i] > arr[i+1])
                return false;
        }
        return true;
    }
    public static void main(String[] args) {
        int arr[] = {23, 23, 23, 23};
        int n = arr.length;
        // System.out.println(isArraySorted(arr, n));

        if (isArraySorted(arr, n)) {
            System.out.println("Array is sorted.");
        }
        else{
            System.out.println("Array is not sorted.");
        }
    }
}
