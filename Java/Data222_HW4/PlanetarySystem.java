import java.util.*;

/**
 * Main planetary system class that manages the tree structure and commands.
 */
public class PlanetarySystem {
    private TreeNode root;

    public void createPlanetSystem(String name, double temperature, double pressure, double humidity, double radiation) {
        if (humidity != 0) {
            System.out.println("Error: Stars cannot have humidity.");
            return;
        }
        root = new TreeNode(name, "Star", new SensorData(temperature, pressure, humidity, radiation));
        System.out.println("Planetary system created with star: " + name);
    }

    public void addPlanet(String name, String parentName, double temperature, double pressure, double humidity, double radiation) {
        addNode(name, "Planet", parentName, temperature, pressure, humidity, radiation);
    }

    public void addSatellite(String name, String parentName, double temperature, double pressure, double humidity, double radiation) {
        addNode(name, "Moon", parentName, temperature, pressure, humidity, radiation);
    }

    private void addNode(String name, String type, String parentName, double temperature, double pressure, double humidity, double radiation) {
        if (root == null) {
            System.out.println("Error: Create the planetary system first.");
            return;
        }
        TreeNode parent = findNodeRecursive(root, parentName);
        if (parent == null) {
            System.out.println("Error: Parent node not found.");
            return;
        }
        TreeNode newNode = new TreeNode(name, type, new SensorData(temperature, pressure, humidity, radiation));
        parent.addChild(newNode);
        System.out.println(type + " " + name + " added to " + parentName);
    }

    public void findRadiationAnomalies(double threshold) {
        if (root == null) return;
    
        System.out.println("Radiation anomalies (above " + threshold + " Sievert):");
    
        List<TreeNode> result = new ArrayList<>();
        findAnomaliesRecursive(root, threshold, result);
    
        if (result.isEmpty()) {
            System.out.println("No anomalies found above this threshold.");
        } else {
            for (TreeNode node : result) {
                System.out.println(node.name + " (" + node.type + "): " + node.data.radiation + " Sievert");
            }
        }
    }
    
    private void findAnomaliesRecursive(TreeNode node, double threshold, List<TreeNode> result) {
        if (node.data.radiation > threshold) {
            result.add(node);
        }
        for (TreeNode child : node.children) {
            findAnomaliesRecursive(child, threshold, result);
        }
    }

    public Stack<String> getPathTo(String targetName) {
        Stack<String> path = new Stack<>();
        if (findPathRecursive(root, targetName, path)) {
            return path;
        } else {
            System.out.println("Error: Node not found.");
            return null;
        }
    }

    private boolean findPathRecursive(TreeNode current, String targetName, Stack<String> path) {
        if (current == null) return false;

        path.push(current.name);

        if (current.name.equals(targetName)) return true;

        for (TreeNode child : current.children) {
            if (findPathRecursive(child, targetName, path)) return true;
        }

        path.pop();
        return false;
    }

    public void printMissionReport() {
        printReportRecursive(root, 0);
    }

    public void printMissionReport(String name) {
        TreeNode node = findNodeRecursive(root, name);
        if (node != null) {
            System.out.println(node.name + " (" + node.type + "): " + node.data);
        } else {
            System.out.println("Error: Node not found.");
        }
    }

    private void printReportRecursive(TreeNode node, int depth) {
        if (node == null) return;
        System.out.println("  ".repeat(depth) + node.name + " (" + node.type + "): " + node.data);
        for (TreeNode child : node.children) {
            printReportRecursive(child, depth + 1);
        }
    }

    private TreeNode findNodeRecursive(TreeNode current, String name) {
        if (current == null) return null;
        if (current.name.equals(name)) return current;
        for (TreeNode child : current.children) {
            TreeNode found = findNodeRecursive(child, name);
            if (found != null) return found;
        }
        return null;
    }
}
