package nl.sogyo.javaopdrachten.Decision_tree;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Application {

    public static void main(String[] args) {
        List<String> data = new ArrayList<>();

        FileObject file = new FileObject("resources/intermediate/decision-tree-data.txt");
        data = file.read();

        System.out.println(data.get(0));
        System.out.println(data.get(0).split(",")[0] + data.get(0).split(",")[1]);

        

    }

}


class TreeType {
}


class FileObject {
    String filename;

    FileObject(String filename) {
        this.filename = filename;
    }

    public ArrayList<String> read() {
        File file = new File(filename);
        ArrayList<String> data = new ArrayList<>();

        try (Scanner x = new Scanner(file)) {
            while (x.hasNextLine()) {
                String data_temp = x.nextLine();
                data.add(data_temp);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
        return data;
    }
}

class Node {
    String data;
    List<Node> children;

    Node(String x) {
        data = x;
        children = new ArrayList<>();
    }
}

class NodeOperations {
    static void addChild(Node parent, Node child) {
        parent.children.add(child);
    }

    static void printChildren(Node parent) {
        System.out.print(parent.data + " -> ");
        for (Node child : parent.children)
            System.out.print(child.data + " ");
        System.out.println();
    }
}
