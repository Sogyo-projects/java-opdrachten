package nl.sogyo.javaopdrachten.Decision_tree;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;


public class Application {
    
    public static void main(String[] args) {
        List<String> data = new ArrayList<>();   
        
        File testFile = new File("../resources/intermediate/decision-tree-data.txt");
        System.out.println("File exists: " + testFile.exists());
        System.out.println("Absolute path: " + testFile.getAbsolutePath());
        
        try{
            InputStream input = Application.class.getClassLoader().getResourceAsStream("/../intermediate/decision-tree-data.txt");
            
            if (input == null) {
                throw new FileNotFoundException("Resource not found.");
            }

            int character;
            while ((character = input.read()) != -1) {
                System.out.print((char)character);
            }
            input.close();
        }   
        catch (Exception e){
            e.printStackTrace();
        }
    }   

}



class TreeType{
}


class FileObject{
    String filename;

    FileObject(String filename){
        this.filename = filename;
    }

    public ArrayList<String> Read(){
        File file = new File(filename);
        ArrayList<String> data = new ArrayList<>();
        
        try (Scanner x = new Scanner(file)){
            while (x.hasNextLine()){
                String data_temp = x.nextLine();
                data.add(data_temp);
            }
        } catch (FileNotFoundException e){
            System.out.println("File not found.");
        }
        return data;
    }
}

class Node{
    String data;
    List<Node> children;

    Node(String x){
        data = x;
        children = new ArrayList<>();
    }

    void addChild(Node child){
        children.add(child);
    }

    void printChildren() {
        System.out.print(data + " -> ");
        for (Node child : children)
            System.out.print(child.data + " ");
        System.out.println(); }
}
