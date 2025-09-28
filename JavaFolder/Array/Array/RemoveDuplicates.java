package Array;

public class RemoveDuplicates {
    public static int removeDupli(int arr[], int n) {
        int i = 0;
        for (int j = 1; j < n; j++) {
            if (arr[i] != arr[j]) {
                i++;
                arr[i] = arr[j];
            }
        }
        return i+1;
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 2, 3, 3, 3, 4, 4, 5, 5 };
        int n = arr.length;
        System.out.println(removeDupli(arr, n));
    }

}
