package nl.sogyo.javaopdrachten.Decision_tree;

import java.io.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Application2 {

    public static void main(String[] args) {
        System.out.println();
        System.out.println("Welkom bij de decision tree. Hiermee kun je bepalen welke boom je voor je hebt a.d.h. van een aantal vragen.");

        TreeFile treeFile = new TreeFile("/intermediate/decision-tree-data.txt");
        treeFile.read();
        treeFile.extract();
        TreeBuilder treebuilder = new TreeBuilder(treeFile.treeData);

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
                treeData.add(new String[]{group1, group2, group3});
            } else {
                treeData.add(new String[]{group1, group2});
            }
        }
    }
}

class TreeNode {
    public String data;
    public Map<String, TreeNode> children = new TreeMap<>();

    TreeNode(String data) {
        this.data = data;
    }
}

class TreeBuilder {
    private final Scanner scanner = new Scanner(System.in);
    private final Map<String, TreeNode> nodeRegistry = new HashMap<>();
    private final List<String[]> treeData;

    TreeBuilder(ArrayList<String[]> treeData) {
        this.treeData = treeData;
    }

    private TreeNode getOrCreateNode(String id) {
        return nodeRegistry.computeIfAbsent(id, k -> new TreeNode("placeholderData"));
    }

    public TreeNode build() {
        for (String[] entry : treeData) {
            TreeNode node = getOrCreateNode(entry[0]);

            if (entry.length == 2) {                                              // in this case its a data declaration
                node.data = entry[1];
            } else if (entry.length == 3) {
                TreeNode tempChildNode = getOrCreateNode(entry[1]);
                node.children.put(entry[2], tempChildNode);
            }
        }
        return nodeRegistry.get(findRoot());
    }

    String askForInput() {
        System.out.print(" (Ja/Nee): ");
        String response = scanner.nextLine().trim();
        if (response.equalsIgnoreCase("Ja")) return "Ja";
        if (response.equalsIgnoreCase("Nee")) return "Nee";
        System.out.println("Antwoord a.u.b. met \"Ja\" or \"Nee\"");
        return askForInput();
    }

    void traverse(TreeNode root) {
        TreeNode currentNode = root;

        while (!currentNode.children.isEmpty()) {
            System.out.print(currentNode.data);
            String response = askForInput();
            currentNode = currentNode.children.get(response);
        }

        System.out.print("De boom is een " + currentNode.data);
    }

    String findRoot() {
        Set<String> parents = new HashSet<>();
        Set<String> children = new HashSet<>();

        for (String[] row : treeData) {
            if (row.length == 3) {
                parents.add(row[0]);
                children.add(row[1]);
            }
        }

        parents.removeAll(children);
        return parents.iterator().next();
    }
}
