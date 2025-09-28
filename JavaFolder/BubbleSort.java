public class BubbleSort {
    private static void bubble(int arr[], int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-i-1; j++) {
                if (arr[j] > arr[j+1]) {
                        int temp = arr[j];
                        arr[j] = arr[j+1];
                        arr[j+1] = temp;
                }
            }
        }
    }
    
    static void printArr(int arr[],int n){
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }       
    public static void main(String[] args) {
        int arr[] = {23, 12, 44, 21, 13};
        int n = arr.length;
        bubble(arr, n);
        printArr(arr, n);
    }
}
