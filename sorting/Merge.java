package sorting;

import java.util.ArrayList;
import java.util.Scanner;

public class Merge {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int low = 0;
        int high = n - 1;

        sort_3 s = new sort_3();
        s.mergeSort(arr, low, high);
        
        for (int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
        }
    }
}

class sort_3 {
    void mergeSort(int[] arr, int low, int high) {
        if (low >= high) {
            return;
        }
        
        int mid = (low + high) / 2;

        mergeSort(arr, low, mid);
        mergeSort(arr, mid + 1, high);

        merge(arr, low, mid, high);
    }

    void merge(int[] arr, int low, int mid, int high){
        int left = low;
        int right = mid + 1;
        ArrayList<Integer> temp = new ArrayList<>();

        while (left <= mid && right <= high){
            if (arr[left] <= arr[right]){
                temp.add(arr[left]);
                left++;
            } else {
                temp.add(arr[right]);
                right++;
            }
        }

        while (left <= mid){
            temp.add(arr[left]);
            left++;
        }

        while (right <= high){
            temp.add(arr[right]);
            right++;
        }

        // Copy sorted temp array back to original array
        for (int i = low; i <= high; i++){
            arr[i] = temp.get(i - low);
        }
    }
}
