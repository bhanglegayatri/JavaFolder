package twoPointers;

public class TwoSum {
    public static int[] solution(int arr[], int n, int target) {
        int right = n, left = 0;
        while (left < right) {
            int curr_sum  = arr[right] + arr[left];
            if (curr_sum == target) {
                return new int[]{left, right};
            }
            else if(curr_sum < target)
                left++;
            else 
                right++;
        }
        return new int[] {-1, -1};
    }

    public static void main(String[] args) {
        int arr[] = {23, 34, 45, 65, 12};
        int n = arr.length-1;
        int target = 46;

        int[] result = solution(arr, n, target);
        
        if (result[0] != 0 && result[1] != 0) {
            System.out.println(result[0] +" "+ result[1]);
        }
        else
            System.out.println(new int[] {-1,-1});
    }

}
