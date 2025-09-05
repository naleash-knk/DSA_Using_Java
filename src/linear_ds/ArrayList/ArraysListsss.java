package linear_ds.ArrayList;
import java.util.*;

public class ArraysListsss {

    public static void main(String [] args){
        ArrayList<Integer> arr = new ArrayList<Integer>();

        for(int i=1;i<8;i++){
            arr.add(i*i);
        }

        System.out.println(arr);

        arr.add(7,64);

        for(int i:arr){
            System.out.println(i);
        }

        arr.remove(5);

        System.out.println(arr);

        System.out.println(arr.size());
        System.out.println(arr.isEmpty());
        System.out.println(arr.contains(36));
        
        ArrayList<Integer> arr0 = new ArrayList<>();

        System.out.println(arr.equals((arr0)));
        System.out.println(arr.equals(arr));

        System.out.println(arr.get(5));
        System.out.println(arr0.isEmpty());
    }
    
}
