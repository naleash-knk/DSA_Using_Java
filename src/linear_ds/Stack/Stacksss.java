package linear_ds.Stack;
import java.util.Stack;

public class Stacksss{
    public static void main(String [] args){
        Stack<String> stack = new Stack<String>();

        stack.push("Apple");
        stack.push("Banana");
        stack.push("Guava");
        stack.push("Kiwi");

        System.out.println(stack);

        String poppedItem = stack.pop();

        System.out.println("Popped Item:"+poppedItem);

        System.out.println(stack);
        System.out.println(stack.peek());

        int index = stack.search("Guava");

        if(index!=-1){
            System.out.println("Element is Present");
        }
        else{
            System.out.println("Element is not present");
        }

        System.out.println(stack.size());
        System.out.println(stack.isEmpty());
    }
    
}
