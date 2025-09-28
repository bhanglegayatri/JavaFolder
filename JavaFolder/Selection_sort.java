public class Selection_sort {
    static void selectionSort(int[] arr, int n){
        for (int i = 0; i < n-1; i++) {
            int mini = i;
            for (int j = i+1; j < n; j++) {
                if (arr[j] < arr[mini]) {
                    mini = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[mini];
            arr[mini] = temp;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

    }
    // static void printArr(int arr[],int n){
    //     for (int i = 0; i < n; i++) {
    //         System.out.print(arr[i] + " ");
    //     }
    // }
    public static void main(String[] args) {
        int arr[] = {12, 34, 11, 33, 26, 10, 30};
        int n = arr.length;
        selectionSort(arr, n);
        // printArr(arr, n);
    }
}
