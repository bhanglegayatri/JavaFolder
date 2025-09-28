import java.util.ArrayList;

public class MergeSortAlgo{
	private static void mergeSort(int arr[], int start, int end){
		if(start >= end) return;
		
		int mid= (start + end)/2;
		
		mergeSort(arr, start, mid);
		mergeSort(arr, mid+1, end);
		merge(arr, start, mid, end);
			
	}
	
	private static void merge(int arr[], int start, int mid, int end){
		int i = start, j = mid + 1;
		ArrayList<Integer> temp = new ArrayList<>();
		while(i <= mid && j <= end){
			if(arr[i] <= arr[j]){   	// simply change sign to sort array in desc order
				temp.add(arr[i]);
				i++;
			}
			else{
				temp.add(arr[j]);
				j++;
			}
		}
		while(i <= mid){
			temp.add(arr[i]);
			i++;
		}
		while(j <= end){
			temp.add(arr[j]);
			j++;
		}

		for(int idx = start; idx <= end; idx++){
			arr[idx] = temp.get(idx - start);
		}
	}

	private static void print(int arr[]){
		for(int num: arr){
			System.out.print(num+" ");
		}
		System.out.println();
	}
	
	public static void main(String args[]){
		int arr[] = {23, 12, 44, 21, 42, 40};
		int start = 0, end = arr.length-1;
		print(arr);
		mergeSort(arr, start, end);
		print(arr);
		
	}
}
