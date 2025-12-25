class BST {
    class Node {
        int key;
        Node left, right;

        Node(int item) {
            key = item;
            left = right = null;
        }
    }

    Node root;

    // Insert method
    Node insert(Node root, int key) {
        if (root == null) return new Node(key);
        if (key < root.key)
            root.left = insert(root.left, key);
        else if (key > root.key)
            root.right = insert(root.right, key);
        return root;
    }

    void insert(int key) {
        root = insert(root, key);
    }

    // Delete method
    Node delete(Node root, int key) {
        if (root == null) return null;

        if (key < root.key)
            root.left = delete(root.left, key);
        else if (key > root.key)
            root.right = delete(root.right, key);
        else {
            // Node with one or no child
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;

            // Node with two children: Get inorder successor (min in the right subtree)
            root.key = minValue(root.right);
            root.right = delete(root.right, root.key);
        }

        return root;
    }

    void delete(int key) {
        root = delete(root, key);
    }

    int minValue(Node root) {
        int min = root.key;
        while (root.left != null) {
            min = root.left.key;
            root = root.left;
        }
        return min;
    }

    // In-order traversal (sorted output)
    void inOrder(Node root) {
        if (root != null) {
            inOrder(root.left);
            System.out.print(root.key + " ");
            inOrder(root.right);
        }
    }

    void printInOrder() {
        System.out.print("In-order: ");
        inOrder(root);
        System.out.println();
    }

    // Optional: Print tree structure (prettier)
    void printTree(Node node, String prefix, boolean isLeft) {
        if (node != null) {
            System.out.println(prefix + (isLeft ? "├── " : "└── ") + node.key);
            printTree(node.left, prefix + (isLeft ? "│   " : "    "), true);
            printTree(node.right, prefix + (isLeft ? "│   " : "    "), false);
        }
    }

    void displayTree() {
        printTree(root, "", false);
    }

    // Main method to test the sequence
    public static void main(String[] args) {
        BST tree = new BST();

        int[] inserts = {20, 7, 10, 25, 4, 1, 2, 12, 30};
        int[] deletes = {12, 1, 20};

        for (int key : inserts)
            tree.insert(key);

        for (int key : deletes)
            tree.delete(key);

        tree.printInOrder();
        tree.displayTree();  // optional visual output
    }
}
