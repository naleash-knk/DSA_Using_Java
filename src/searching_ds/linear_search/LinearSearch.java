package searching_ds.linear_search;

public class LinearSearch{
    public static int linearSearch(int[] arr,int target){
        if(arr==null){
            return -1;
        }

        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args){
        int[] arr = {2,3,45,55,67,89,90,101};
        int target = 67;
        int index = linearSearch(arr,target);

        if(index==-1){
            System.out.println("Element is not found");
        }
        else{
            System.out.println("Element is Found @ "+index);
        }
    }
}