package Hashing.quadratic_probing;

import java.util.Arrays;

public class QuadraticProbing {

    private int[] HashTable;
    private int tableSize;

    QuadraticProbing(int size){
        this.tableSize=size;
        HashTable = new int[tableSize];

        Arrays.fill(HashTable,-1);
    }

    public int hofx(int x){
        return x%tableSize;
    }

    public void insert(int key){
        int index = hofx(key);
        int originIndex = index;

        int i=0;
        while(HashTable[index]!=-1){
            index = (originIndex+(i*i))%tableSize;
            i++;

            if(index==tableSize){
                System.out.println("Array is Full Can't able to add elements");
                return;
            }
        }

        HashTable[index]=key;
    }

    public boolean search(int key){
        int index = hofx(key);
        int originIndex = index;

        int i=0;
        while(HashTable[index]!=-1){
            if(HashTable[index]==key){
                return true;
            }
            index = (originIndex+(i*i))%tableSize;
            i++;

            if(index==tableSize){
                return false;
            }
        }

        return false;
    }

    public void delete(int key){
        int index = hofx(key);
        int originIndex = index;

        int i=0;

        while(HashTable[index]!=-1){
            if(HashTable[index]==key){
                HashTable[index]=-1;
                System.out.println("Key :"+ key+" is deleted");
                return;
            }

            index = (originIndex+(i*i))%tableSize;
            i++;

            if(index==tableSize){
                System.out.println("Element Not Found to delete");
                return;
            }
        }

        System.out.println("Element Not Found to delete");
    }

    public void printHashTable(){
        for(int i=0;i<tableSize;i++){
            System.out.println("Index "+i+": "+HashTable[i]);
        }
    }

    public static void main(String[] args) {

        QuadraticProbing lp = new QuadraticProbing(10);

        lp.insert(2);
        lp.insert(12);
        lp.insert(3);
        lp.insert(13);
        lp.insert(4);
        lp.insert(10);
        lp.insert(14);

        lp.printHashTable();

        System.out.println((lp.search(4)==true)?"Found":"Not Found");

        lp.delete(10);

        lp.printHashTable();
        
    }
    
}
