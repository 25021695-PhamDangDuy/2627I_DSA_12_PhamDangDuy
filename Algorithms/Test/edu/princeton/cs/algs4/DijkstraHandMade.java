package edu.princeton.cs.algs4;

import java.lang.reflect.Array;
import java.util.Arrays;

public class DijkstraHandMade {
    public void find(int[][] graph, int source) {
        int v = source;
        int length = graph[0].length;

        int[] P = new int[length];
        int[] D = new int[length];
        boolean[] explored = new boolean[length];

        for (int i = 0; i < length; i++) {
            P[i] = -1;
            D[i] = Integer.MAX_VALUE;
            explored[i] = false;
        }

        print(P, "p");
        print(D, "d");

        D[v] = 0;
        int count = length;
        while (count > 0) {
            explored[v] = true;

            System.out.println("New Round");

            for (int i = 0; i < length; i++) {
                if (graph[v][i] != 0 && graph[v][i] + D[v] < D[i] && !explored[i]) {
                    D[i] = graph[v][i] + D[v];
                    P[i] = v;
                }
            }

            System.out.println("For : 1");
            print(P, "p");
            print(D, "d");

            int minVal = Integer.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (D[i] < minVal && !explored[i]) {
                    minVal = D[i];
                    v = i;
                }
            }

            System.out.println("For : 2");
            print(P, "p");
            print(D, "d");
            System.out.println("V: " + v);

            count--;
        }
        System.out.println(Arrays.toString(P));;
        System.out.println(Arrays.toString(D));;

    }

    private void print(int[] a, String name){
        System.out.println(name + " : " + Arrays.toString(a));
    }

    public static void main(String[] args) {
        int Graph[][] = new int[][] { { 0, 4, 2, 0, 0, 0}, { 4, 0, 1, 5, 0, 0}, { 2, 1, 0, 8, 10, 0},
                { 0, 5, 8, 0, 2, 6}, { 0, 0, 10, 2, 0, 3}, { 0, 0, 0, 6, 3, 0} };
        DijkstraHandMade T = new DijkstraHandMade();
        T.find(Graph,0);

    }
}
