package edu.princeton.cs.algs4;

import java.util.Arrays;

public class MaxPriorityQueue <T extends Comparable<T>>{
    T[] heap;
    int size;

    public MaxPriorityQueue(int N){
        heap =(T[]) new Comparable[N + 1];
        size = 0;
    }

    private void swim(int k){
        while(k > 1 && isLess(k/2,k)){
            swap(k,k/2);
            k /= 2;
        }
    }

    public void sink(int k) {
        while (2 * k <= size) {
            int j = 2 * k;

            if (j < size && isLess(j, j + 1)) {
                j++;
            }

            if (!isLess(k, j)) {
                break;
            }

            swap(k, j);
            k = j;
        }
    }

    public void insertion(T t){
        heap[++size] = t;
        swim(size);
    }

    public T deletion() {
        if (size == 0) {
            throw new IllegalStateException("Priority Queue is empty");
        }

        T head = heap[1];

        swap(1, size);
        heap[size] = null;
        size--;

        if (size > 0) {
            sink(1);
        }

        return head;
    }

    public boolean isEmpty(int i){
        return !(i <= size);
    }
    private void swap(int i, int j){
        T temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    private boolean isLess(int i, int j){
        if(heap[i].compareTo(heap[j]) >= 0){
            return false;
        }else {
            return true;
        }
    }


    public static void main(){
        MaxPriorityQueue<Integer> pq = new MaxPriorityQueue<>(8);
        System.out.println(Arrays.toString(pq.heap));
        pq.insertion(3);
        System.out.println(Arrays.toString(pq.heap));
        pq.insertion(5);
        System.out.println(Arrays.toString(pq.heap));
        pq.insertion(4);
        pq.insertion(7);
        pq.insertion(8);
        System.out.println(Arrays.toString(pq.heap));
        System.out.println(pq.deletion());
        System.out.println(Arrays.toString(pq.heap));
    }
}
