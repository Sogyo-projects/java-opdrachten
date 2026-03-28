package nl.sogyo.javaopdrachten.Decision_tree;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Application2 {

    public static void main(String[] args){
        // read datafile
        // construct recipe
        // build tree
        // execute tree
    }
}


class TreeFile{
    private String filename;
    private ArrayList<String[]> treeData;
    //private ... treeRecipe;

    TreeFile(String filename) {
        this.filename = filename;
    }

    public void read(){
        // read file containing data on tree
        // construct file containing data

        File file = new File(filename);

        try (Scanner x = new Scanner(file)) {
            while (x.hasNextLine()) {
                String line = x.nextLine();
                String[] data_temp = line.split(",");

                for (int i = 0; i < data_temp.length; i++) {
                    data_temp[i] = data_temp[i].trim();
                }

                treeData.add(data_temp);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }

    data process() {
        // process data file
        // construct ordered recipe for tree
    }
}

class Node {}