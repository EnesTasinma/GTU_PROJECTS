import java.util.*;

/**
 * Manages a planetary system represented as a tree structure of celestial objects.
 * Allows creating a system, adding planets and satellites, validating sensor data,
 * detecting anomalies, and generating mission reports.
 */
public class PlanetarySystem {
    private TreeNode root;

    /**
     * Creates a new planetary system with a single star as the root node.
     *
     * @param name        the name of the star
     * @param temperature the temperature of the star (Kelvin)
     * @param pressure    the pressure of the star (Pascals)
     * @param humidity    the humidity of the star (must be 0)
     * @param radiation   the radiation of the star (Sievert)
     */
    public void createPlanetSystem(String name, double temperature, double pressure, double humidity, double radiation) {
        if (root != null) {
            System.err.println("Error: Planetary system already exists.");
            return;
        }
        if (!validateSensorData("Star", humidity, pressure, radiation)) return;

        root = new TreeNode(name, "Star", new SensorData(temperature, pressure, humidity, radiation));
        System.out.println("Planetary system created with star: " + name);
    }

    /**
     * Adds a planet as a child to a star or another planet.
     * Only one direct planet is allowed per parent.
     *
     * @param name        the name of the planet
     * @param parentName  the name of the parent node (star or planet)
     * @param temperature the temperature of the planet
     * @param pressure    the pressure of the planet
     * @param humidity    the humidity of the planet (0–100)
     * @param radiation   the radiation of the planet
     */
    public void addPlanet(String name, String parentName, double temperature, double pressure, double humidity, double radiation) {
        if (root == null) {
            System.err.println("Error: Create the planetary system first.");
            return;
        }

        if (!validateSensorData("Planet", humidity, pressure, radiation)) return;
        if (nodeExists(name)) {
            System.err.println("Error: A node with this name \"" + name +  "\" already exists.");
            return;
        }

        TreeNode parent = findNodeRecursive(parentName);
        if (parent == null) {
            System.err.println("Error: Parent planet/star not found.");
            return;
        }

        if (!(parent.getType().equals("Star") || parent.getType().equals("Planet"))) {
            System.err.println("Error: Planets can only be added to stars or other planets.");
            return;
        }

        long planetChildren = parent.getChildren().stream()
            .filter(child -> child.getType().equals("Planet"))
            .count();

        if (planetChildren > 0) {
            System.err.println("Error: " + parentName + " already has a planet child.");
            return;
        }

        TreeNode newNode = new TreeNode(name, "Planet", new SensorData(temperature, pressure, humidity, radiation));
        parent.addChild(newNode);
        System.out.println("Planet " + name + " added to " + parentName);
    }

    /**
     * Adds a satellite (moon) to a planet or another moon.
     *
     * @param name        the name of the satellite
     * @param parentName  the name of the parent node (planet or moon)
     * @param temperature the temperature of the satellite
     * @param pressure    the pressure of the satellite
     * @param humidity    the humidity of the satellite (0–100)
     * @param radiation   the radiation of the satellite
     */
    public void addSatellite(String name, String parentName, double temperature, double pressure, double humidity, double radiation) {
        if (root == null) {
            System.err.println("Error: Create the planetary system first.");
            return;
        }

        if (!validateSensorData("Moon", humidity, pressure, radiation)) return;
        if (nodeExists(name)) {
            System.err.println("Error: A node with this name \"" + name + "\" already exists.");
            return;
        }

        TreeNode parent = findNodeRecursive(parentName);
        if (parent == null) {
            System.err.println("Error: Parent\" " + parentName+  " \"not found.");
            return;
        }

        if (parent.getType().equals("Star")) {
            System.err.println("Error: Cannot add satellites to a star.");
            return;
        }

        TreeNode newNode = new TreeNode(name, "Moon", new SensorData(temperature, pressure, humidity, radiation));
        parent.addChild(newNode);
        System.out.println("Satellite " + name + " added to " + parentName);
    }

    /**
     * Searches for celestial objects whose radiation exceeds a threshold.
     *
     * @param threshold the radiation threshold in Sieverts
     */
    public void findRadiationAnomalies(double threshold) {
        if (root == null) return;

        System.out.println("Radiation anomalies (above " + threshold + " Sievert):");

        List<TreeNode> result = new ArrayList<>();
        findAnomaliesRecursive(root, threshold, result);

        if (result.isEmpty()) {
            System.err.println("No anomalies found above this threshold.");
        } else {
            for (TreeNode node : result) {
                System.out.println(node.getName() + " (" + node.getType() + "): " + node.getData().getRadiation() + " Sievert");
            }
        }
    }

    /**
     * Retrieves the path from the star to the given target node.
     *
     * @param targetName the name of the node to trace a path to
     * @return a stack of node names from the star to the target node,
     *         or null if not found
     */
    public Stack<String> getPathTo(String targetName) {
        Stack<String> path = new Stack<>();
        if (findPathRecursive(root, targetName, path)) {
            return path;
        } else {
            System.err.println("Error: Node \"" + targetName + "\" not found");
            return null;
        }
    }

    /**
     * Prints the full mission report by traversing the entire tree.
     */
    public void printMissionReport() {
        printReportRecursive(root, 0);
    }

    /**
     * Prints the mission report of a specific celestial object.
     *
     * @param name the name of the node to report
     */
    public void printMissionReport(String name) {
        TreeNode node = findNodeRecursive(name);
        if (node != null) {
            System.out.println(node.getName() + " (" + node.getType() + "): " + node.getData());
        } else {
            System.err.println("Error: Node \"" + name + "\" not found");
        }
    }

    // ------------------ Private Helper Methods ------------------

    /**
     * Checks whether a node with the given name already exists.
     *
     * @param name the name to search for
     * @return true if node exists, false otherwise
     */
    private boolean nodeExists(String name) {
        return findNodeRecursive(name) != null;
    }

    /**
     * Validates humidity data based on the object type.
     *
     * @param type     the type of celestial object
     * @param humidity the humidity value
     * @return true if valid, false otherwise
     */
    private boolean validateSensorData(String type, double humidity, double pressure, double radiation) {
        if(pressure < 0 || radiation < 0){
            System.err.println("Error: Pressure or Radiation cannot be less than zero!");
            return false;
        }
        if (type.equals("Star")) {
            if (humidity != 0) {
                System.err.println("Error: Stars cannot have humidity.");
                return false;
            }
        } else {
            if (humidity < 0 || humidity > 100) {
                System.err.println("Error: Humidity must be between 0 and 100 for planets and satellites.");
                return false;
            }
        }
        return true;
    }

    /**
     * Recursively finds radiation anomalies in the tree.
     */
    private void findAnomaliesRecursive(TreeNode node, double threshold, List<TreeNode> result) {
        if (node.getData().getRadiation() > threshold) {
            result.add(node);
        }
        for (TreeNode child : node.getChildren()) {
            findAnomaliesRecursive(child, threshold, result);
        }
    }

    /**
     * Recursively searches for a node by name and builds the path to it.
     */
    private boolean findPathRecursive(TreeNode current, String targetName, Stack<String> path) {
        if (current == null) return false;

        path.push(current.getName());

        if (current.getName().equals(targetName)) return true;

        for (TreeNode child : current.getChildren()) {
            if (findPathRecursive(child, targetName, path)) return true;
        }

        path.pop();
        return false;
    }

    /**
     * Recursively prints the report of each node in a tree-like format.
     */
    private void printReportRecursive(TreeNode node, int depth) {
        if (node == null) return;
        System.out.println("  ".repeat(depth) + node.getName() + " (" + node.getType() + "): " + node.getData());
        for (TreeNode child : node.getChildren()) {
            printReportRecursive(child, depth + 1);
        }
    }

    /**
     * Recursively searches for a node by name.
     */
    private TreeNode findNodeRecursive(String name) {
        if (root == null) return null;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();

            if (current.getName().equals(name)) {
                return current;
            }

            queue.addAll(current.getChildren());
        }

        return null;
    }
}
