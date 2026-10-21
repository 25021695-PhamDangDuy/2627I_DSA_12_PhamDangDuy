package edu.princeton.cs.algs4;

import java.util.Arrays;

public class CountingSort {

    /**
     * Sắp xếp Counting Sort
     *
     * @param arr: mảng cần sắp xếp
     * @param max: Giá trị tự nhiên lớn nhất
     */
    public int[] sort(int[] arr, int max) {
        //Part 1: Tạo mảng Prefix Sum
        int[] count = new int[max + 1]; //Index sẽ chạy từ 0 tới max (thay vì max - 1)
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;

            int[] c = {arr[i]};
            printStepbyStep(count, c, 1);
        }
        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];

            int[] c = {i - 1, i};
            printStepbyStep(count, c, 2);
        }

        int[] output = new int[arr.length];
        //Part 2: Sắp xếp phần tử
        for (int i = 0; i < arr.length; i++) {
            int c = arr[i];
            output[count[c] - 1] = c;
            count[c]--;

            int[] temp = {c, count[c] + 1};
            printStepbyStep(output, temp, 3);
        }
        return output;
    }

    private void printStepbyStep(int[] arr, int[] exchange, int step) {
        if (step == 1) {
            System.out.println("Step 1 - Count:");
            System.out.println("    Duyệt được số : " + exchange[0] + " -> Cộng 1 vào mảng count = " + Arrays.toString(arr));
        } else if (step == 2) {
            System.out.println("Step 2 - Prefix Sum");
            System.out.println("    Cộng index  i - 1 = " + exchange[0] + " vào index i = " + exchange[1] + " được mảng count = " + Arrays.toString(arr));
        } else {
            System.out.println("Step 3 - Sort");
            System.out.println("    Duyệt được số: " + exchange[0] + " có prefix là : " + exchange[1] + " Cho vào mảng output được: " + Arrays.toString(arr));
        }
    }


    void main() {
        int[] c = {4,2,2,8,3,3,1};
        System.out.println("Mảng sorted: " + Arrays.toString(sort(c, 8)));


    }
}

