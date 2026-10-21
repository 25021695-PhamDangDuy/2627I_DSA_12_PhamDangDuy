package edu.princeton.cs.algs4;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ShellSort {
    public void sort(int[] arr){
        int n = arr.length;

        for(int gap = n / 2; gap > 0; gap /= 2){
            for(int i = gap; i < n; i++){
                int key = arr[i];
                int j = i;

                while(j >= gap && arr[j - gap] > arr[j]){
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = key;

            }
        }
    }

    public void main(String[] args){
        int[] arr = {1,3,210,2,1,2,3,12,3,21,3};
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
