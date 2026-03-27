package nl.sogyo.javaopdrachten.Decision_tree;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;


public class Application {

    public static void main(String[] args) {
        ArrayList<String[]> data = new ArrayList<>();

        FileObject file = new FileObject("..\\resources\\intermediate\\decision-tree-data.txt");
        data = file.read();
//        for (String[] x : data) {
//            for (String a : x){
//                System.out.print(a);
//            }
//            System.out.println("");
//
//        }
        TreeClass treeObject = new TreeClass(data);

        String root = treeObject.findRoot();
        System.out.println(root);

        Node tree = treeObject.buildTree(new Node(root, treeObject.findData(root)));
        System.out.println(tree.children);
        System.out.println(tree.name);
        System.out.println(treeObject.findChildren(tree.name));
        System.out.println();
        System.out.println(treeObject.treeData.stream().filter(a -> a.length == 3).filter(a -> a[0].equals(root)).toList());
        System.out.println();
        NodeOperations.printChildren(tree);
        NodeOperations.printEntireTree(tree, "");

        NodeOperations.printEntireTree(tree.children.get(0), "");
    }
}

class TreeClass {
    private final TreeMap<String, Node> treeList = new TreeMap<>();
    public final ArrayList<String[]> treeData;
    private Node tree; // Root node
    private ArrayList<String> nodeList;

    TreeClass(ArrayList<String[]> treeData) {
        this.treeData = treeData;
    }

    String findRoot() {
        List<String> parentList = new ArrayList<>();
        List<String> childList = new ArrayList<>();
        ;
        List<String[]> childDesignationList = new ArrayList<>();
        String root;

        childDesignationList = treeData.stream().filter(dataRow -> dataRow.length == 3).toList();
        for (String[] row : childDesignationList) {
            parentList.add(row[0].trim());
            childList.add(row[1].trim());
        }
        root = parentList.stream().filter(child -> !childList.contains(child)).toList().get(0);
        return root;
    }

    String[] findChildren(String nodeName) {
        // Filter rows that have 3 elements (Parent, Child, Choice)
        List<String[]> children = treeData.stream()
                .filter(a -> a.length == 3 && a[0].equals(nodeName))
                .toList();

        if (children.isEmpty()) return null;

        // Return the IDs of the two children found
        return new String[]{children.get(0)[1], children.get(1)[1]};
    }

    String findData(String nodeName) {
        List<String[]> dataAssignment = treeData.stream().filter(a -> a.length == 2).filter(a -> a[0].trim().equals(nodeName.trim())).toList();
        return dataAssignment.get(0)[1];
    }

    Node buildTree(Node node) {
        if (findChildren(node.name) != null) {
            for (String child : findChildren(node.name)) {
                Node childNode = new Node(child, findData(child));
                childNode = buildTree(childNode);
                NodeOperations.addChild(node, childNode);
            }
        }
        return node;
    }
}

class FileObject {
    String filename;

    FileObject(String filename) {
        this.filename = filename;
    }

    public ArrayList<String[]> read() {
        File file = new File(filename);
        ArrayList<String[]> data = new ArrayList<>();

        try (Scanner x = new Scanner(file)) {
            while (x.hasNextLine()) {
                String line = x.nextLine();
                String[] data_temp = line.split(",");

                for (int i = 0; i < data_temp.length; i++) {
                    data_temp[i] = data_temp[i].trim();
                }

                data.add(data_temp);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
        return data;
    }
}

class Node {
    String name;
    String data;
    List<Node> children;

    Node(String name, String data) {
        this.data = data;
        this.name = name;
        children = new ArrayList<>();
    }
}

class NodeOperations {
    public static void addChild(Node parent, Node child) {
        parent.children.add(child);
    }

    public static void printChildren(Node parent) {
        System.out.print(parent.name + " -> ");
        for (Node child : parent.children)
            System.out.print(child.name + " ");
        System.out.println();
    }

    public static void printEntireTree(Node node, String indent) {
        // 1. Print the current node's name and data
        System.out.println(indent + "└── " + node.name + ": " + node.data);

        // 2. Loop through every child and call this same method again
        for (Node child : node.children) {
            // We add spaces to the indent so the children look nested
            printEntireTree(child, indent + "    ");
        }
    }
}

