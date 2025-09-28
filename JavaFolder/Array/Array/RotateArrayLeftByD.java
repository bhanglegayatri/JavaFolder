package Array;

import java.util.ArrayList;
// import java.util.Collections;

public class RotateArrayLeftByD {
    public static void reverseArray(ArrayList<Integer> arr, int start , int end) {
        while (start < end) {
            // Collections.swap(arr, start, end);
            int temp = arr.get(start);
            arr.set(start, arr.get(end));
            arr.set(end, temp);
            start++;
            end--;
        }
    }
    public static ArrayList<Integer> LeftRotateArrayByD(ArrayList<Integer> arr, int n, int k) {
        k = k %n;
        
        reverseArray(arr, 0, k-1);
        reverseArray(arr, k, n-1);
        reverseArray(arr, 0, n-1);
        
        return arr;
    }
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.add(5);
        arr.add(6);

        int n = arr.size();
        int k = 3;

        LeftRotateArrayByD(arr, n, k);
        for (int num : arr) {
            System.out.print(num+" ");
        }
    }
}


/*    BRUTE FORCE APPROACH
    Time complexity : O(n)
    Space Complexity: O(k)

---------------------------------------------------------------

 * public class RotateArrayLeftByD {
    public static ArrayList<Integer> LeftRotateArrayByD(ArrayList<Integer> arr, int n, int k) {
        ArrayList<Integer> temp = new ArrayList<>();
        k = k %n;
        
        // Add k elements to temporay array
        for (int i = 0; i < k; i++) {
            temp.add(arr.get(i));
        }

        // move elements from k+1 by k shifts
        for (int i = k; i < n; i++) {
            arr.set(i-k, arr.get(i));
        }

        // append temporary array to original array
        // for (int i = n-k; i < n; i++) {
        //     arr.set(i, temp.get(i - (n-k)));
        // }
        for (int i = 0; i < k; i++) {
            arr.set(n - k + i, temp.get(i));
        }
        return arr;
    }
 * 
 */