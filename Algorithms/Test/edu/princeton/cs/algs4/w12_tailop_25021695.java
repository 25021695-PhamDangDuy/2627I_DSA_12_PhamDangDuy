package edu.princeton.cs.algs4;

import java.util.*;

class Cell {
    public int r, c;

    public Cell(int i, int j) {
        r = i;
        c = j;
    }
}

class Solution {

    static int[][] grid;
    static boolean[][] visited;
    static int N, M;

    static int count_connected(int row, int col) {
        int cnt = 0;

        Queue<Cell> queue = new LinkedList<>();

        visited[row][col] = true;
        queue.add(new Cell(row, col));

        int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};

        while (!queue.isEmpty()) {
            Cell cell = queue.poll();
            cnt++;

            for (int k = 0; k < 8; k++) {
                int nr = cell.r + dr[k];
                int nc = cell.c + dc[k];

                if (nr >= 0 && nr < N &&
                        nc >= 0 && nc < M &&
                        grid[nr][nc] == 1 &&
                        !visited[nr][nc]) {

                    visited[nr][nc] = true;
                    queue.add(new Cell(nr, nc));
                }
            }
        }

        return cnt;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        N = scanner.nextInt();
        M = scanner.nextInt();

        grid = new int[N][M];
        visited = new boolean[N][M];

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                grid[i][j] = scanner.nextInt();
                visited[i][j] = false;
            }
        }

        int max = 0;

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {

                if (grid[i][j] == 0 || visited[i][j]) {
                    continue;
                }

                int cnt = count_connected(i, j);

                if (cnt > max) {
                    max = cnt;
                }
            }
        }

        System.out.println(max);

        scanner.close();
    }
}
