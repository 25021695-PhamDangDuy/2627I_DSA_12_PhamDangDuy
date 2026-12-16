package edu.princeton.cs.algs4;
public class w9_tailop_25021695 {
    static class Node {
        char data;
        int firstChild;
        int nextSibling;

        Node(char data, int firstChild, int nextSibling) {
            this.data = data;
            this.firstChild = firstChild;
            this.nextSibling = nextSibling;
        }
    }

    static Node[] tree;
    static int n;

    static int findParent(int x) {
        for (int i = 0; i < n; i++) {
            int p = tree[i].firstChild;

            while (p != -1) {
                if (p == x) {
                    return i;
                }

                p = tree[p].nextSibling;
            }
        }

        return -1;
    }

    static int findFirstChild(int x) {
        return tree[x].firstChild;
    }

    static int findNextSibling(int x) {
        return tree[x].nextSibling;
    }

    public static void main(String[] args) {
        n = 7;
        tree = new Node[n];

        tree[0] = new Node('A', 1, -1);
        tree[1] = new Node('B', 4, 2);
        tree[2] = new Node('C', -1, 3);
        tree[3] = new Node('D', 6, -1);
        tree[4] = new Node('E', -1, 5);
        tree[5] = new Node('F', -1, -1);
        tree[6] = new Node('G', -1, -1);

        int x = 5;

        int parent = findParent(x);
        int child = findFirstChild(1);
        int sibling = findNextSibling(1);

        System.out.println("Bo cua F: " +
                (parent == -1 ? "Khong co" : tree[parent].data));

        System.out.println("Con truong cua B: " +
                (child == -1 ? "Khong co" : tree[child].data));

        System.out.println("Em lien ke cua B: " +
                (sibling == -1 ? "Khong co" : tree[sibling].data));

    }
}
