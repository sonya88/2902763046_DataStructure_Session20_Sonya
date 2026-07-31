// Class Node khusus Binary Tree
class NodeBT {
    int key;
    NodeBT left, right;

    public NodeBT(int item) {
        key = item;
        left = right = null;
    }
}

public class BinaryTreeDemo {
    NodeBT root;

    void preorder(NodeBT node) {
        if (node == null) return;
        System.out.print(node.key + " ");
        preorder(node.left);
        preorder(node.right);
    }

    void inorder(NodeBT node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.key + " ");
        inorder(node.right);
    }

    void postorder(NodeBT node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.key + " ");
    }

    void printTree(NodeBT node, String prefix, boolean isTail) {
        if (node != null) {
            System.out.println(prefix + (isTail ? "└── " : "├── ") + node.key);
            if (node.left != null || node.right != null) {
                if (node.left != null) {
                    printTree(node.left, prefix + (isTail ? "    " : "│   "), node.right == null);
                }
                if (node.right != null) {
                    printTree(node.right, prefix + (isTail ? "    " : "│   "), true);
                }
            }
        }
    }

    public static void main(String[] args) {
        BinaryTreeDemo tree = new BinaryTreeDemo();

        System.out.println("=== 1. Membangun Node Binary Tree ===");
        /*
                 10
               /    \
             20      30
            /  \    /
          40    50 60
        */
        tree.root = new NodeBT(10);
        tree.root.left = new NodeBT(20);
        tree.root.right = new NodeBT(30);
        tree.root.left.left = new NodeBT(40);
        tree.root.left.right = new NodeBT(50);
        tree.root.right.left = new NodeBT(60);
        System.out.println("Selesai membuat node 10, 20, 30, 40, 50, dan 60.");

        System.out.println("\n=== 2. Visualisasi Binary Tree ===");
        tree.printTree(tree.root, "", true);

        System.out.println("\n=== 3. Operasi Traversal ===");
        System.out.print("Preorder Traversal  (Root-Left-Right) : ");
        tree.preorder(tree.root);
        System.out.println();

        System.out.print("Inorder Traversal   (Left-Root-Right) : ");
        tree.inorder(tree.root);
        System.out.println();

        System.out.print("Postorder Traversal (Left-Right-Root) : ");
        tree.postorder(tree.root);
        System.out.println();
    }
}