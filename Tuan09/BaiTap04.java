import java.util.*;
class Solution {
    //Bài tập số 04 - tìm tổ tiên chung sâu nhất của 2 node con a và b
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int n = scanner.nextInt();
        Solution sol = new Solution();
        BST bst = sol.new BST();

        for (int i = 0; i < n; i++) {
            if (scanner.hasNextInt()) {
                bst.put(scanner.nextInt());
            }
        }

        if (scanner.hasNextInt()) {
            int v1 = scanner.nextInt();
            int v2 = scanner.nextInt();

            Integer ans = bst.lca(v1, v2);
            if (ans != null) {
                System.out.println(ans);
            }
        }

        scanner.close();
    }

    class Node{
        int key;
        Node left;
        Node right;

        public Node(int key){
            this.key = key;
        }
    }

    public class BST {
        private Node root;

        public boolean isEmpty() {
            return root == null;
        }

        public void put(int key) {
            root = put(root, key);
        }

        private Node put(Node x, int key) {
            if (x == null) return new Node(key);
            if (key < x.key) {
                x.left = put(x.left, key);
            } else if (key > x.key) {
                x.right = put(x.right, key);
            }
            return x;
        }

        public Integer lca(int key1, int key2) {
            Node x = lca(root, key1, key2);
            return (x == null) ? null : x.key;
        }

        private Node lca(Node x, int key1, int key2) {
            if (x == null) return null;
            if (key1 < x.key && key2 < x.key) {
                return lca(x.left, key1, key2);
            }
            if (key1 > x.key && key2 > x.key) {
                return lca(x.right, key1, key2);
            }
            return x;
        }
    }
}
