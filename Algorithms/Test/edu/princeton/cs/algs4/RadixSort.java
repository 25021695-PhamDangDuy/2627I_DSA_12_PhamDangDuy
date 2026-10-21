package edu.princeton.cs.algs4;

import java.util.Arrays;

public class RadixSort {

    /**
     * Thuật tooán sắp xếp đếm ver Stable
     * @param arr mảng input
     * @param place vị trí duyệt trong mảng
     */
    public void CountingSort(int[] arr,int place){
        int[] temp = new int[arr.length]; // Mảng chứa phần tử sau khi sort tạm thời
        int[] count = new int[10]; // Index: từ 0 tới 9
        System.out.println("===========[CountingSort]===========");
        //Part 1: Prefix SUM
        for(int i = 0; i < arr.length; i++){
            int c = (arr[i] / place) % 10;
            count[c]++;

            System.out.println("Part 1: " + c + " | mảng count = " + Arrays.toString(count));
        }
        for(int i = 1; i < count.length; i++){
            count[i] += count[i - 1];

            System.out.println("Part 2 - Prefix Sum" + Arrays.toString(count));
        }

        //Part 2: Sắp xếp
        for(int i = arr.length - 1; i >= 0; i--){
            int c = (arr[i] / place) % 10;
            temp[count[c] - 1] = arr[i];
            count[c] --;

            System.out.println("Part 3 - Sort: " + Arrays.toString(temp));
        }

        //Part 3: Copy value đã có từ temp vào mảng gốc
        for(int i = 0; i < arr.length; i++){
            arr[i] = temp[i];
        }
        System.out.println("Copy hoàn tất: arr = " + Arrays.toString(arr) + " | temp = " + Arrays.toString(temp));
    }

    public int getMaxium(int[] arr){
        int rs = 0;
        for(int i = 0; i < arr.length; i++){
            if(rs <= arr[i]){
                rs = arr[i];
            }
        }
        return rs;
    }

    public void RadixSort(int[] arr, int max){
        System.out.println("===========[RadixSort]===========");
        int lastPlace = 0;
        while(max >= 10){
            //Lưu ý: max có thể dưới 10 từ đầu -> cần kiểm tra thêm
            if(lastPlace == 0){
                lastPlace += 10;
            }else {
                lastPlace *= 10;
            }
            max /= 10;
        }
        System.out.println("Max :" + max + " có hàng " + lastPlace);
        System.out.println("Tiến hành dùng hàm radixSort()");
        for(int i = 1 ; i <= lastPlace ; i *= 10){
            CountingSort(arr,i);
        }

    }

    void main() {
        System.out.println("======================[Chương trình mô phỏng thuật toán Radix Sort]===============");
        int[] c = {101, 11, 1001, 111, 100, 110};
        System.out.println("Mảng input: " + Arrays.toString(c));
        int max =getMaxium(c);
        System.out.println("Đã tìm thấy max: " + max);
        System.out.println("Tiến hành radix sort");
        RadixSort(c,max);
        System.out.println("==============================[Đã xong]============================================");
        System.out.println("Mảng sorted: " + Arrays.toString(c));


    }
}
