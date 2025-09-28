public class QuickSortAlgo {

    public void quicksort(int arr[], int low, int high) {
        if (low < high) {
            int pIndex = partition(arr, low, high);
            quicksort(arr, low, pIndex - 1);
            quicksort(arr, pIndex + 1, high);
        }
    }

    public static int partition(int arr[], int low, int high) {
        int pivot = arr[low];
        int i = low, j = high;

        while (i < j) {
            while (arr[i] <= pivot && i < high  )
                i++;
            while (arr[j] > pivot && j > low )
                j--;

            if (i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;

        return j;
    }

    public static void main(String[] args) {
        int arr[] = { 23, 12, 45, 22, 15, 56 };
        int n = arr.length - 1;

        QuickSortAlgo qs = new QuickSortAlgo();

        System.out.println("Array before sorting: ");
        for (int i : arr) {
            System.out.print(i + " ");
        }

        qs.quicksort(arr, 0, n);
        System.out.println("\nAfter sorting: ");

        for (int i : arr) {
            System.out.print(i + " ");
        }

    }
}
