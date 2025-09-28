package Array;

import java.util.ArrayList;
import java.util.Collections;

public class MoveZerosToEnd {
    public static ArrayList<Integer> moveZerosToEnd(ArrayList<Integer> arr, int n) {
        // ArrayList<Integer> temp = new ArrayList<>();

       // optimal solution
       int j = -1;
       for(int i =0; i<n; i++){
            if(arr.get(i) == 0){
                j = i;
                break;
            }
       }
       for (int i = j+1; i < n; i++) {
            if(arr.get(i) != 0){
                Collections.swap(arr, i, j);
                j++;
            }
       }
        return arr;
    }

    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(14);
        arr.add(0);
        arr.add(5);
        arr.add(0);
        arr.add(06);
        arr.add(4);

        int n = arr.size();

        for (int num : arr) {
            System.out.print(num+" ");
        }

        moveZerosToEnd(arr, n);

        System.out.println();
        for (int num : arr) {
            System.out.print(num+" ");
        }
    }

}


/*
    brute force solution
 * public static ArrayList<Integer> moveZerosToEnd(ArrayList<Integer> arr, int n) {
        ArrayList<Integer> temp = new ArrayList<>();

        // step 1
        for (int i = 0; i < n; i++) {
            if(arr.get(i) != 0)
                temp.add(arr.get(i));
        }
        // step 2
        for (int i = 0; i < temp.size(); i++) {
            arr.set(i, temp.get(i));
        }
        // step 3
        for (int i = temp.size()+1; i < n; i++) {
            arr.set(i, 0);
        }
        return arr;
    }
 * 
 * 
 */
