package linear_ds.ArrayDeque;
import java.util.*;

public class ArraysDequeess {
    public static void main(String [] args){
        ArrayDeque<Integer> arr = new ArrayDeque<>();

        arr.add(10);
        arr.addFirst(20);
        arr.offer(30);
        arr.offerFirst(40);

        System.out.println(arr);

        arr.addLast(50);
        arr.offerLast(60);

        System.out.println(arr);

        System.out.println(arr.peekFirst());
        System.out.println(arr.getFirst());
        System.out.println(arr.peekLast());
        System.out.println(arr.getLast());

        arr.pollFirst();
        arr.removeFirst();
        arr.pollLast();
        arr.removeLast();

        System.out.println(arr);
    }
    
}
