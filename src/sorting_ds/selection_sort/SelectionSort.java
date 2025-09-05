package sorting_ds.selection_sort;

import java.util.Arrays;

public class SelectionSort {
    public static void selectionSort(int[] arr){
        int n = arr.length;

        for(int i=0;i<n-1;i++){
            int minInd=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[minInd]){
                    minInd=j;
                }
            }

            int temp = arr[minInd];
            arr[minInd]=arr[i];
            arr[i]=temp;
        }

    }
    public static void main(String [] args){
        int[] arr = {8,0,7,1,3,2};

        System.out.println(Arrays.toString(arr));

        selectionSort(arr);

        System.out.println(Arrays.toString(arr));


    }
}
