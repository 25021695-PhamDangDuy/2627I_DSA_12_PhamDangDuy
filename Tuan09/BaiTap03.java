import java.io.*;
import java.util.*;
class Solution1 {

    static class Node {
        int key;
        Node left;
        Node right;

        Node(int key) {
            this.key = key;
        }
    }

    static class BST {
        private Node root;

        public void insert(int key) {
            root = insert(root, key);
        }

        private Node insert(Node x, int key) {
            if (x == null) {
                return new Node(key);
            }
            if (key < x.key) {
                x.left = insert(x.left, key);
            } else if (key > x.key) {
                x.right = insert(x.right, key);
            }
            return x;
        }

        public void printPreorder() {
            preorder(root);
            System.out.println();
        }

        private void preorder(Node x) {
            if (x == null) {
                return;
            }
            System.out.print(x.key + " ");
            preorder(x.left);
            preorder(x.right);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int n = scanner.nextInt();
        BST bst = new BST();

        for (int i = 0; i < n; i++) {
            if (scanner.hasNextInt()) {
                bst.insert(scanner.nextInt());
            }
        }

        bst.printPreorder();
        scanner.close();

    }
}
