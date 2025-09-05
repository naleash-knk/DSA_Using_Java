package DynamicProgramming.fibonacci_series;

public class IterativeWithTabulation {

    public long iterativeFibonacci(int n){

        long[] arr = new long[n+1];

        arr[0]=0;
        arr[1]=1;

        for(int i=2;i<=n;i++){
            arr[i]=arr[i-1]+arr[i-2];
        }

        return arr[n];
    }

    public static void main(String[] args) {

        IterativeWithTabulation it = new IterativeWithTabulation();

        long res = it.iterativeFibonacci(5);

        System.out.println(res);
        
    }
    
}
