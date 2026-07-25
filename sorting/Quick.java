package sorting;

import java.util.Scanner;

public class Quick {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int low = 0;
        int high = n - 1;

        sort_4 s = new sort_4();
        s.quickSort(arr, low, high);

        for (int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
        }
    }
}

class sort_4 {
    void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int partition_index = quick(arr,low,high);
            quickSort(arr,low,partition_index-1);
            quickSort(arr,partition_index+1, high);
        }
       
    }

    int quick(int[] arr, int low, int high){
       int pivot = arr[low];
       int i = low;
       int j = high;

       while( i < j ){

        while(arr[i] <= pivot && i <= high - 1){
        i++;
        } 
        while(arr[j] > pivot && j >= low + 1){
        j--;
        }
        if(i<j){
          int temp = arr[i];
          arr[i] = arr[j];
          arr[j] = temp;
       }
    }
      // Final swap to place pivot in correct position

        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;
    return j;
    }
}
