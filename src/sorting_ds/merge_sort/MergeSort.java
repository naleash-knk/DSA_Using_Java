package sorting_ds.merge_sort;

import java.util.Arrays;

public class MergeSort {

    public static void main(String [] args){
        int[] arr = {64,34,25,12,22,11,90};

        System.out.println("Original array: "+Arrays.toString(arr));

        mergeSort(arr,0,arr.length-1);

        System.out.println("Sorted Array: "+Arrays.toString(arr));
    }

    public static void mergeSort(int[] arr, int l, int r){
        if(l<r){
            System.out.println();
            System.out.println("mergeSort:");
            System.out.println("l:"+l);
            System.out.println("r:"+r);
            int m =(l+r)/2;

            System.out.println("m: "+m);


            mergeSort(arr,l,m);
            mergeSort(arr,m+1,r);

            mergesort(arr,l,m,r);
        }

    }

    public static void mergesort(int[] arr, int l,int m,int r){
        System.out.println();
        System.out.println("mergesort");

        System.out.println("l: "+l);
        System.out.println("m: "+m);
        System.out.println("r: "+r);

        int n1=m-l+1;
        int n2=r-m;

        System.out.println("n1:"+n1);
        System.out.println("n2:"+n2);

        int[] L = new int[n1];
        int[] R = new int[n2];

        for(int i=0;i<n1;++i){
            L[i]=arr[l+i];
        }

        System.out.println("L:"+Arrays.toString(L));

        for(int j=0;j<n2;++j){
            R[j]=arr[m+1+j];
        }

        System.out.println("R:"+Arrays.toString(R));

        int i=0,j=0,k=l;
        
        while(i<n1 && j<n2){
            if(L[i] <= R[j]){
                arr[k]=L[i];
                i++;
            }
            else{
                arr[k]=R[j];
                j++;
            }
            k++;
        }

        while(i<n1){
            arr[k]=L[i];
            i++;
            k++;
        }

        while(j<n2){
            arr[k]=R[j];
            j++;
            k++;
        }
    }
}
