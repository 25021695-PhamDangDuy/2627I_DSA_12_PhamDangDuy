import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

public class BaiTap05 {
    class Result {

        /*
         * Complete the 'missingNumbers' function below.
         *
         * The function is expected to return an INTEGER_ARRAY.
         * The function accepts following parameters:
         *  1. INTEGER_ARRAY arr
         *  2. INTEGER_ARRAY brr
         */

        // Cách 1: Sử dụng bảng băm
        public static List<Integer> missingNumbers(List<Integer> arr, List<Integer> brr) {
            Map<Integer, Integer> freqArr = new HashMap<>();
            for (int x : arr) {
                freqArr.put(x, freqArr.getOrDefault(x, 0) + 1);
            }

            Map<Integer, Integer> freqBrr = new HashMap<>();
            for (int x : brr) {
                freqBrr.put(x, freqBrr.getOrDefault(x, 0) + 1);
            }

            List<Integer> missing = new ArrayList<>();
            for (Map.Entry<Integer, Integer> entry : freqBrr.entrySet()) {
                int val = entry.getKey();
                int countBrr = entry.getValue();
                int countArr = freqArr.getOrDefault(val, 0);
                if (countBrr > countArr) {
                    missing.add(val);
                }
            }

            Collections.sort(missing);
            return missing;
        }

        //Cách 2: sử dụng sorting
        public static List<Integer> missingNumbers2(List<Integer> arr, List<Integer> brr) {
            List<Integer> sortedArr = new ArrayList<>(arr);
            List<Integer> sortedBrr = new ArrayList<>(brr);
            Collections.sort(sortedArr);
            Collections.sort(sortedBrr);

            List<Integer> missing = new ArrayList<>();
            int i = 0, j = 0;

            while (j < sortedBrr.size()) {
                int valBrr = sortedBrr.get(j);
                if (i < sortedArr.size() && sortedArr.get(i).equals(valBrr)) {
                    i++;
                    j++;
                } else {
                    if (missing.isEmpty() || !missing.get(missing.size() - 1).equals(valBrr)) {
                        missing.add(valBrr);
                    }
                    j++;
                }
            }

            return missing;
        }

        //Cách 3: sử dụng sắp xếp đếm
        public static List<Integer> missingNumbers3(List<Integer> arr, List<Integer> brr) {
            int minVal = Integer.MAX_VALUE;
            int maxVal = Integer.MIN_VALUE;
            for (int x : brr) {
                if (x < minVal) minVal = x;
                if (x > maxVal) maxVal = x;
            }

            int range = maxVal - minVal + 1;
            // diff[idx] = (số lần xuất hiện trong brr) - (số lần xuất hiện trong arr)
            int[] diff = new int[range];

            for (int x : brr) {
                diff[x - minVal]++;
            }
            for (int x : arr) {
                if (x >= minVal && x <= maxVal) {
                    diff[x - minVal]--;
                }
            }

            List<Integer> missing = new ArrayList<>();
            for (int idx = 0; idx < range; idx++) {
                if (diff[idx] > 0) {
                    missing.add(minVal + idx);
                }
            }

            return missing;
        }
    }

    public class Solution {
        public static void main(String[] args) throws IOException {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

            int n = Integer.parseInt(bufferedReader.readLine().trim());

            List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                    .map(Integer::parseInt)
                    .collect(toList());

            int m = Integer.parseInt(bufferedReader.readLine().trim());

            List<Integer> brr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                    .map(Integer::parseInt)
                    .collect(toList());

            List<Integer> result = Result.missingNumbers(arr, brr);

            bufferedWriter.write(
                    result.stream()
                            .map(Object::toString)
                            .collect(joining(" "))
                            + "\n"
            );

            bufferedReader.close();
            bufferedWriter.close();
        }
    }

}
