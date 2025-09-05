package backtracking_recursion.TowerOfHanoi;

public class TowerOfHanoi {

    public static void towerOfHanoi(int n, char source,char destination, char auxilary){

        if(n==1){
            System.out.println("Move disk 1 from "+source+" to "+destination);
            return;
        }

        towerOfHanoi(n-1, source, auxilary, destination);
        System.out.println("Moved "+n+" from "+source+" to "+destination);

        towerOfHanoi(n-1, auxilary, destination, source);
        System.out.println("Moved "+n+" from "+source+" to "+destination);
    }

    public static void main(String[] args) {
        int numberOfDisks = 3;

        towerOfHanoi(numberOfDisks, 'A', 'C', 'B');
    }
    
}
