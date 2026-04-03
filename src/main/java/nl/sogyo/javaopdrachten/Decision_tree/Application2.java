package nl.sogyo.javaopdrachten.Decision_tree;

import java.io.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Application2 {

    public static void main(String[] args) {

        TreeFile file = new TreeFile("/intermediate/decision-tree-data.txt");
        file.read();
        file.extract();
        System.out.println(file.data);

        TreeBuilder treebuilder = new TreeBuilder(file.treeData);
        TreeNode tree = treebuilder.build();

        treebuilder.traverse(tree);
    }
}

class TreeFile {
    private final String filename;
    String data;
    ArrayList<String[]> treeData = new ArrayList<>();
    private static final Pattern EXPRESSIONPATTERN = Pattern
            .compile("^(\\w+),\\s*([^,\\n]+)(?:,\\s*(.*))?$", Pattern.MULTILINE); // flexible regex that can process the treedata that is in one string

    TreeFile(String filename) {
        this.filename = filename;
    }

    public void read() {
        InputStream inputstream = Application2.class.getResourceAsStream(filename);
        if (inputstream != null) {
            data = new BufferedReader(new InputStreamReader(inputstream))
                    .lines()
                    .collect(Collectors.joining("\n"));
        }
    }

    public void extract() {
        Matcher matcher = EXPRESSIONPATTERN.matcher(data);

        while (matcher.find()) {
            String group1 = matcher.group(1);
            String group2 = matcher.group(2);
            String group3 = matcher.group(3);

            if (group3 != null && !group3.isEmpty()) {
                // Line has 3 parts
                treeData.add(new String[]{group1, group2, group3});
            } else {
                // Line has 2 parts
                treeData.add(new String[]{group1, group2});
            }
        }
    }
}

class TreeNode {
    public String data;
    public Map<String,TreeNode> children = new TreeMap<>();

    TreeNode(String data) {
        this.data = data;
    }
}

class TreeBuilder {
    Map<String, TreeNode> nodeRegistry = new HashMap<>();
    public TreeNode tree;
    private final List<String[]> treeData;

    TreeBuilder(ArrayList<String[]> treeData) {
        this.treeData = treeData;
    }

    public TreeNode build(){
        for (String[] entry : treeData) {
            if (entry.length == 2) {                                              // in this case its a data declaration
                if (nodeRegistry.containsKey(entry[0])) {
                    nodeRegistry.get(entry[0]).data = entry[1];
                } else {
                    TreeNode tempNode = new TreeNode(entry[1]);
                    nodeRegistry.put(entry[0], tempNode);
                }
            }
            if (entry.length == 3) {                                               // child declaration
                if (nodeRegistry.containsKey(entry[0])) {
                    if (nodeRegistry.containsKey(entry[1])) {
                        nodeRegistry.get(entry[0]).children.put(entry[2], nodeRegistry.get(entry[1]));
                    } else {
                        TreeNode tempChildNode = new TreeNode("placeholderData");
                        nodeRegistry.put(entry[1], tempChildNode);
                        nodeRegistry.get(entry[0]).children.put(entry[2], nodeRegistry.get(entry[1]));
                    }

                } else {
                    TreeNode tempNode = new TreeNode("placeholderData");
                    nodeRegistry.put(entry[0], tempNode);

                    if (nodeRegistry.containsKey(entry[1])) {
                        tempNode.children.put(entry[2], nodeRegistry.get(entry[1]));
                    } else {
                        TreeNode tempChildNode = new TreeNode("placeholderData");
                        nodeRegistry.put(entry[1], tempChildNode);
                        tempNode.children.put(entry[2], nodeRegistry.get(entry[1]));
                    }
                }
            }
        }
        return nodeRegistry.get(findRoot());
    }

//    void traverse(TreeNode tree){
//
//    }

    String findRoot(){
        List<String> parentList = new ArrayList<>();
        List<String> childList = new ArrayList<>();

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
}
