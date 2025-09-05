package linear_ds.ArraysData;


public class ArraysData {
    public static void main(String [] args){
        int[] numbers = new int[5];

        for(int i=0;i<numbers.length;i++){
            numbers[i]=i*10;
        }


        for(int i=numbers.length-1;i>=0;i--){
            System.out.println(numbers[i]);
        }

        int[] numbs = {3,9,12,15,18,24,27};

        numbs[3]= 51;

        System.out.println(numbs[3]);

    
        
        for(int j: numbs){
            System.out.println(j);
        }
    }

    
}
