package Heap;

import java.util.Arrays;

public class Heap {
    private int[] heaps;
    private int size;
    private boolean isMinHeap;

    public Heap(int capacity, boolean isMinHeap){
        this.heaps = new int[Math.max(1, capacity)];
        this.size = 0;
        this.isMinHeap = isMinHeap;
    }

    private int parent(int i){ return (i-1)/2; }
    private int leftChild(int i){ return (2*i+1); }
    private int rightChild(int i){ return (2*i+2); }

    public void swap(int i, int j){
        int temp = heaps[i];
        heaps[i] = heaps[j];
        heaps[j] = temp;
    }

    public void heapifyBottomToUp(int i){
        if (i == 0) return;
        int parentIndex = parent(i);
        if (isMinHeap){
            if (heaps[i] < heaps[parentIndex]){
                swap(i, parentIndex);
                heapifyBottomToUp(parentIndex);
            }
        } else {
            if (heaps[i] > heaps[parentIndex]){
                swap(i, parentIndex);
                heapifyBottomToUp(parentIndex);
            }
        }
    }

    public void heapifyUpToDown(int i){
        int left = leftChild(i);
        int right = rightChild(i);
        int extremum = i;

        if (isMinHeap){
            if (left < size && heaps[left] < heaps[extremum]) extremum = left;
            if (right < size && heaps[right] < heaps[extremum]) extremum = right;
        } else {
            if (left < size && heaps[left] > heaps[extremum]) extremum = left;
            if (right < size && heaps[right] > heaps[extremum]) extremum = right;
        }

        if (extremum != i){
            swap(i, extremum);
            heapifyUpToDown(extremum);
        }
    }

    public void insert(int key){
        if (size == heaps.length){
            heaps = Arrays.copyOf(heaps, Math.max(1, size * 2));
        }
        heaps[size] = key;
        heapifyBottomToUp(size);
        size++;
    }

    public int delete(){
        if (size == 0) throw new IllegalStateException("Heap is Empty");
        int root = heaps[0];
        heaps[0] = heaps[size - 1];
        size--;
        heapifyUpToDown(0);
        return root;
    }

    public int[] heapSort(){
        if (size == 0) return new int[0];
        Heap temp = new Heap(size, false);
        for (int i = 0; i < size; i++) temp.insert(heaps[i]);
        int[] sorted = new int[size];
        for (int i = size - 1; i >= 0; i--){
            sorted[i] = temp.delete();
        }
        return sorted;
    }

    public void printHeap(){
        for (int i = 0; i < size; i++){
            System.out.print(heaps[i] + (i < size - 1 ? " " : ""));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Heap minHeap = new Heap(10, true);
        Heap maxHeap = new Heap(10, false);
        int[] values = {10, 20, 15, 30, 40};

        System.out.println("Min Heap");
        for (int value : values) minHeap.insert(value);
        minHeap.printHeap();

        System.out.println("Max Heap");
        for (int value : values) maxHeap.insert(value);
        maxHeap.printHeap();

        System.out.println("Heap Sort:");
        int[] sortedMin = minHeap.heapSort();
        System.out.println("Sorted minHeap: " + Arrays.toString(sortedMin));
        int[] sortedMax = maxHeap.heapSort();
        System.out.println("Sorted maxHeap: " + Arrays.toString(sortedMax));

        System.out.println("Deleted from min-Heap: " + minHeap.delete());
        minHeap.printHeap();
        System.out.println("Deleted from min-Heap: " + minHeap.delete());
        minHeap.printHeap();

        System.out.println("Deleted from max-Heap: " + maxHeap.delete());
        maxHeap.printHeap();
        System.out.println("Deleted from max-Heap: " + maxHeap.delete());
        maxHeap.printHeap();
    }
}
