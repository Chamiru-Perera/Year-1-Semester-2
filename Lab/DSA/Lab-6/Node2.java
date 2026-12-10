import java.util.Scanner;

class Node2 {
    int empNo;
    String name;
    Node2 left, right;

    public Node2(int empNo, String name) {
        this.empNo = empNo;
        this.name = name;
        left = right = null;
    }

    public void displayNode() {
        System.out.println("Employee Number: " + empNo + ", Name: " + name);
    }
}

class Tree {
    Node2 root;

    public void insert(int empNo, String name) {
        Node2 newNode = new Node2(empNo, name);
        if (root == null) {
            root = newNode;
            return;
        }
        Node2 current = root, parent;
        while (true) {
            parent = current;
            if (empNo < current.empNo) {
                current = current.left;
                if (current == null) {
                    parent.left = newNode;
                    return;
                }
            } else {
                current = current.right;
                if (current == null) {
                    parent.right = newNode;
                    return;
                }
            }
        }
    }

    public Node2 findRecursive(int empNo) {
        return findRecursiveHelper(root, empNo);
    }

    private Node2 findRecursiveHelper(Node2 node, int empNo) {
        if (node == null || node.empNo == empNo) return node;
        if (empNo < node.empNo) return findRecursiveHelper(node.left, empNo);
        else return findRecursiveHelper(node.right, empNo);
    }

    public void inOrder() {
        inOrderHelper(root);
    }

    private void inOrderHelper(Node2 node) {
        if (node != null) {
            inOrderHelper(node.left);
            node.displayNode();
            inOrderHelper(node.right);
        }
    }

    public void preOrder() {
        preOrderHelper(root);
    }

    private void preOrderHelper(Node2 node) {
        if (node != null) {
            node.displayNode();
            preOrderHelper(node.left);
            preOrderHelper(node.right);
        }
    }

    public void postOrder() {
        postOrderHelper(root);
    }

    private void postOrderHelper(Node2 node) {
        if (node != null) {
            postOrderHelper(node.left);
            postOrderHelper(node.right);
            node.displayNode();
        }
    }

    public void deleteAll() {
        root = null;
    }
}

class EmployeeTreeApp {
    public static void main(String[] args) {
        Tree tree = new Tree();

        // i. Create a tree with 10 employee nodes
        tree.insert(149, "Anusha");
        tree.insert(167, "Kosala");
        tree.insert(47, "Dinusha");
        tree.insert(66, "Mihiri");
        tree.insert(159, "Jayani");
        tree.insert(118, "Nimal");
        tree.insert(195, "Nishantha");
        tree.insert(34, "Avodya");
        tree.insert(105, "Bimali");
        tree.insert(133, "Sampath");

        System.out.println("Inorder Traversal:");
        tree.inOrder();

        System.out.println("\nPreorder Traversal:");
        tree.preOrder();

        System.out.println("\nPostorder Traversal:");
        tree.postOrder();

        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEnter employee number to search: ");
        int searchEmpNo = scanner.nextInt();
        Node2 found = tree.findRecursive(searchEmpNo);
        if (found != null) {
            System.out.println("Employee found:");
            found.displayNode();
        } else {
            System.out.println("Employee not found.");
        }

        tree.deleteAll();
        System.out.println("\nAll nodes deleted.");

        System.out.println("Inorder Traversal After Deletion:");
        tree.inOrder();
    }
}