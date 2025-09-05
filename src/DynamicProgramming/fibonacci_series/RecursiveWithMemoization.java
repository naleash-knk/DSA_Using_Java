package DynamicProgramming.fibonacci_series;

import java.util.HashMap;

public class RecursiveWithMemoization{

    HashMap<Integer,Long> memo = new HashMap<>();

    public  long recursiveFibonacci(int n){

        if(n<=1){
            return n;
        }

        if(memo.containsKey(n)){
            return memo.get(n);
        }

        long result = recursiveFibonacci(n-2)+recursiveFibonacci(n-1);
        memo.put(n,result);

        return result;
    }

    public static void main(String[] args) {

        RecursiveWithMemoization rm = new RecursiveWithMemoization();

        long fib5 = rm.recursiveFibonacci(5);

        System.out.println(fib5);
        
    }
}