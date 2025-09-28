package Array;

import java.util.ArrayList;

public class UnionOf2Arrays {
    public static ArrayList<Integer> FindUnion(ArrayList<Integer> arr1, int n, ArrayList<Integer> arr2, int m) {
        int i = 0, j = 0;
        ArrayList<Integer> union = new ArrayList<>();

        while (i < n && j < m) {
            // Case 1: arr1[i] is smaller
            if (arr1.get(i) < arr2.get(j)) {
                if (union.isEmpty() || union.get(union.size() - 1) != arr1.get(i)) {
                    union.add(arr1.get(i));
                }
                i++;
            }
            // Case 2: arr2[j] is smaller
            else if (arr2.get(j) < arr1.get(i)) {
                if (union.isEmpty() || union.get(union.size() - 1) != arr2.get(j)) {
                    union.add(arr2.get(j));
                }
                j++;
            }
            // Case 3: Both elements are equal
            else {
                if (union.isEmpty() || union.get(union.size() - 1) != arr1.get(i)) {
                    union.add(arr1.get(i));
                }
                i++;
                j++;
            }
        }

        // Add remaining elements from arr1
        while (i < n) {
            if (union.isEmpty() || union.get(union.size() - 1) != arr1.get(i)) {
                union.add(arr1.get(i));
            }
            i++;
        }

        // Add remaining elements from arr2
        while (j < m) {
            if (union.isEmpty() || union.get(union.size() - 1) != arr2.get(j)) {
                union.add(arr2.get(j));
            }
            j++;
        }

        return union;
    }

    public static void main(String[] args) {
        ArrayList<Integer> arr1 = new ArrayList<>();
        arr1.add(1);
        arr1.add(2);
        arr1.add(3);
        arr1.add(3);
        arr1.add(6);
        arr1.add(6);

        ArrayList<Integer> arr2 = new ArrayList<>();
        arr2.add(1);
        arr2.add(1);
        arr2.add(3);
        arr2.add(4);
        arr2.add(5);
        arr2.add(6);

        int n = arr1.size();
        int m = arr2.size();
        ArrayList<Integer> Union = FindUnion(arr1, n, arr2, m);

        System.out.println("Union of arr1 and arr2 is ");
        for (int val: Union)
            System.out.print(val+" ");
    }

}



/*
 *      // brute force solution
 * public static ArrayList<Integer> FindUnion(ArrayList<Integer> arr1,int n, ArrayList<Integer> arr2, int m ) {
        HashSet<Integer> s1 = new HashSet<>();
        ArrayList<Integer> union = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            s1.add(arr1.get(i));
        }
        for (int j = 0; j < m; j++) {
            s1.add(arr2.get(j));
        }
        for (int num : s1) {
            union.add(num);
        }
        return union;
 * 
 */