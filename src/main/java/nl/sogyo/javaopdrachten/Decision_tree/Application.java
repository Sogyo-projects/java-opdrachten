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

        FileObject file = new FileObject("../resources/intermediate/decision-tree-data.txt");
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
        Node tree = treeObject.buildTree(new Node(root, treeObject.findData(root)));
        NodeOperations.printChildren(tree);
    }
}

class TreeClass {
    private TreeMap<String, Node> treeList = new TreeMap<>();
    private ArrayList<String[]> treeData;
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
        List<String[]> childAssignment = treeData.stream().filter(a -> a.length == 3).filter(a -> a[0].equals(nodeName)).toList();

        if (childAssignment.size() != 0 && childAssignment.get(0)[2].toUpperCase().equals("YES")) {
            String[] temp = childAssignment.get(0);
            childAssignment.set(0, childAssignment.get(1));
            childAssignment.set(1, temp);
            return new String[]{childAssignment.get(0)[1], childAssignment.get(1)[1]};
        }
        return null;
    }

    String findData(String nodeName) {
        List<String[]> dataAssignment = treeData.stream().filter(a -> a.length == 2).filter(a -> a[0].equals(nodeName)).toList();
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
                String[] data_temp = x.nextLine().split(",");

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
        System.out.print(parent.data + " -> ");
        for (Node child : parent.children)
            System.out.print(child.data + " ");
        System.out.println();
    }
}

