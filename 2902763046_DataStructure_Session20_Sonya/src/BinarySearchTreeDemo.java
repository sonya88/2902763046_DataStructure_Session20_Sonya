// Class Node khusus Binary Search Tree
class NodeBST {
    int key;
    NodeBST left, right;

    public NodeBST(int item) {
        key = item;
        left = right = null;
    }
}

public class BinarySearchTreeDemo {
    NodeBST root;

    // --- OPERASI INSERT ---
    void insert(int key) {
        root = insertRec(root, key);
    }

    NodeBST insertRec(NodeBST root, int key) {
        if (root == null) {
            root = new NodeBST(key);
            return root;
        }
        if (key < root.key) {
            root.left = insertRec(root.left, key);
        } else if (key > root.key) {
            root.right = insertRec(root.right, key);
        }
        return root;
    }

    // --- OPERASI SEARCH ---
    boolean search(int key) {
        return searchRec(root, key);
    }

    boolean searchRec(NodeBST root, int key) {
        if (root == null) return false;
        if (root.key == key) return true;
        if (key < root.key) return searchRec(root.left, key);
        return searchRec(root.right, key);
    }

    // --- OPERASI DELETE ---
    void deleteKey(int key) {
        root = deleteRec(root, key);
    }

    NodeBST deleteRec(NodeBST root, int key) {
        if (root == null) return root;

        if (key < root.key) {
            root.left = deleteRec(root.left, key);
        } else if (key > root.key) {
            root.right = deleteRec(root.right, key);
        } else {
            // Node dengan 1 atau 0 child
            if (root.left == null) return root.right;
            else if (root.right == null) return root.left;

            // Node dengan 2 child: ambil successor terkeil di subtree kanan
            root.key = minValue(root.right);
            root.right = deleteRec(root.right, root.key);
        }
        return root;
    }

    int minValue(NodeBST root) {
        int minv = root.key;
        while (root.left != null) {
            minv = root.left.key;
            root = root.left;
        }
        return minv;
    }

    // --- TRAVERSAL INORDER ---
    void inorder() {
        inorderRec(root);
        System.out.println();
    }

    void inorderRec(NodeBST root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.key + " ");
            inorderRec(root.right);
        }
    }

    public static void main(String[] args) {
        BinarySearchTreeDemo bst = new BinarySearchTreeDemo();

        System.out.println("=== 1. Membangun & Menyisipkan Data ke BST ===");
        int[] elements = {50, 30, 20, 40, 70, 60, 80};
        for (int el : elements) {
            bst.insert(el);
        }

        System.out.print("Inorder Traversal (Data Terurut): ");
        bst.inorder();

        System.out.println("\n=== 2. Operasi Pencarian ===");
        int searchKey = 40;
        System.out.println("Apakah " + searchKey + " ada di BST? " + bst.search(searchKey));
        searchKey = 90;
        System.out.println("Apakah " + searchKey + " ada di BST? " + bst.search(searchKey));

        System.out.println("\n=== 3. Operasi Penghapusan ===");
        System.out.println("Menghapus node 20 (Leaf Node)...");
        bst.deleteKey(20);
        System.out.print("Inorder Traversal setelah hapus 20: ");
        bst.inorder();

        System.out.println("Menghapus node 30 (Node dengan 1 anak)...");
        bst.deleteKey(30);
        System.out.print("Inorder Traversal setelah hapus 30: ");
        bst.inorder();

        System.out.println("Menghapus node 50 (Root / Node dengan 2 anak)...");
        bst.deleteKey(50);
        System.out.print("Inorder Traversal setelah hapus 50: ");
        bst.inorder();
    }
}