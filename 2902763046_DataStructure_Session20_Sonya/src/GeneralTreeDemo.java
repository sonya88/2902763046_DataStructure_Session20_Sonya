import java.util.ArrayList;
import java.util.List;

// Class Node khusus General Tree (Bisa punya banyak child)
class NodeGeneral {
    String name;
    String role;
    List<NodeGeneral> children;

    public NodeGeneral(String name, String role) {
        this.name = name;
        this.role = role;
        this.children = new ArrayList<>();
    }

    public void addChild(NodeGeneral child) {
        this.children.add(child);
    }
}

public class GeneralTreeDemo {
    public static void printTree(NodeGeneral node, String indent, boolean isLast) {
        System.out.println(indent + (isLast ? "└── " : "├── ") + node.name + " (" + node.role + ")");

        for (int i = 0; i < node.children.size(); i++) {
            boolean lastChild = (i == node.children.size() - 1);
            printTree(node.children.get(i), indent + (isLast ? "    " : "│   "), lastChild);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Membangun Struktur General Tree (Struktur Organisasi) ===");
        
        // Root Node
        NodeGeneral root = new NodeGeneral("Budi", "CEO");

        // Level 1 Nodes
        NodeGeneral managerIT = new NodeGeneral("Siti", "Manager IT");
        NodeGeneral managerHR = new NodeGeneral("Andi", "Manager HR");
        NodeGeneral managerFinance = new NodeGeneral("Dewi", "Manager Finance");

        root.addChild(managerIT);
        root.addChild(managerHR);
        root.addChild(managerFinance);

        // Level 2 Nodes (Leaves)
        managerIT.addChild(new NodeGeneral("Rian", "Backend Dev"));
        managerIT.addChild(new NodeGeneral("Dina", "Frontend Dev"));
        managerIT.addChild(new NodeGeneral("Eko", "DevOps"));
        managerHR.addChild(new NodeGeneral("Rina", "Recruiter"));

        System.out.println("\n=== 2. Visualisasi Hirarki Pohon ===");
        printTree(root, "", true);
    }
}