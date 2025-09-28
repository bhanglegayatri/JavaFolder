package Array;

public class Largest {
    private static int LargestValue(int arr[], int n){
        int max = Integer.MIN_VALUE;
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int arr[] = {1, 23, 45, 12, 34};
        int n = 5;
        System.out.println(LargestValue(arr, n));

    }
}
