package linear_ds.Queue;
import java.util.Queue;
import java.util.LinkedList;

public class Queuessss {
    void main(){
        Queue<Integer> myQueue = new LinkedList<>();

        myQueue.add(10);
        myQueue.offer(20);
        myQueue.add(30);
        myQueue.offer(40);

        System.out.println(myQueue);
        System.out.println(myQueue.peek());

        int removedItem = myQueue.remove();
        
        System.out.println(removedItem);

        System.out.println(myQueue);

        int removedItem1 = myQueue.remove();

        System.out.println(removedItem1);

        System.out.println(myQueue);

    }
    
}
