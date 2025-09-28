package Array;
public class SecSmallLarge{
    public static int findSeclargest(int[] arr, int n){
        int secLarge = Integer.MIN_VALUE;
        int largest = Integer.MIN_VALUE;
    
        for(int i=0; i<n; i++){
            if(arr[i] > largest){
                secLarge = largest;
                largest = arr[i];
            }
            else if(arr[i] >= secLarge && arr[i] != largest){
                secLarge = arr[i];
            }
    
        }
        return secLarge;
    }
    
    public static int findSecSmallest(int arr[], int n){
        int smallest = Integer.MAX_VALUE;
        int secSmall = Integer.MAX_VALUE;
    
        for(int i=0; i<n; i++){
            if(arr[i] < smallest){
                secSmall = smallest;
                smallest = arr[i];	
            }
            else if(arr[i] < secSmall && arr[i] != smallest){
                secSmall = arr[i];
            }
        }
        return secSmall;
    }
    
        public static void main(String args[]){
            int arr[] = {23, 45, 11, 2, 54, 5};
            int n = arr.length;
            
            int secSmallest = findSecSmallest(arr, n);
            int secLargest = findSeclargest(arr, n);
    
            System.out.println("Second Smallest: "+secSmallest + "\nSecond Largest: "+secLargest);
        }
    }
    