package binary_search_tree;

import java.util.Scanner;

public class least_common_ancestor_LCA {

    static Node insert(Node root, int val) {

        if(root == null) {
            return new Node(val);
        }

        if(val < root.data) {
            root.left = insert(root.left, val);
        }
        else if(val > root.data) {
            root.right = insert(root.right, val);
        }

        return root;
    }

    static Node lca(Node root, int a, int b) {

        if(root == null) {
            return null;
        }

        if(a < root.data && b < root.data) {
            return lca(root.left, a, b);
        }

        if(a > root.data && b > root.data) {
            return lca(root.right, a, b);
        }

        return root;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Node root = null;

        int n = sc.nextInt();

        // Insert nodes into BST
        for(int i = 0; i < n; i++) {
            root = insert(root, sc.nextInt());
        }

        // Read two nodes
        int a = sc.nextInt();
        int b = sc.nextInt();

        // Find LCA
        Node ans = lca(root, a, b);

        if(ans != null) {
            System.out.println("LCA: " + ans.data);
        }
        else {
            System.out.println("LCA not found");
        }

        sc.close();
    }
}