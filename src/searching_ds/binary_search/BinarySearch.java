package searching_ds.binary_search;

public class BinarySearch {
    public static int binarySearch(int[] arr,int target){
        int low = 0;
        int high = arr.length-1;
        int mid = (low+high)/2;
        while(mid<high){
            if(arr[mid]==target){
                return mid;
            }
            if(arr[mid]<target){
                ++mid;
            }
            if(arr[mid]>target){
                --mid;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1,3,5,7,10,15};
        int target =100;
        int index = binarySearch(arr,target);
        if(index==-1){
            System.out.println("Element not found");
        }
        else{
            System.out.println("Element is found @ "+index);
        }
    }
}
