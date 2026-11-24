import java.util.ArrayList;
import java.util.List;

/**
 * Represents a node in the planetary system tree structure.
 * Each node corresponds to a celestial object (Star, Planet, or Moon)
 * and contains its name, type, sensor data, and any child nodes.
 */
public class TreeNode {
    private String name;
    private String type; // Star, Planet, Moon
    private SensorData data;
    private List<TreeNode> children;

    /**
     * Constructs a TreeNode with the specified name, type, and sensor data.
     *
     * @param name the name of the celestial object
     * @param type the type of the object ("Star", "Planet", or "Moon")
     * @param data the environmental sensor data associated with this object
     */
    public TreeNode(String name, String type, SensorData data) {
        this.name = name;
        this.type = type;
        this.data = data;
        this.children = new ArrayList<>();
    }

    /**
     * Adds a child node to this node.
     *
     * @param child the TreeNode to be added as a child
     */
    public void addChild(TreeNode child) {
        this.children.add(child);
    }

    /**
     * Returns the name of the celestial object.
     *
     * @return the name of this node
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the type of the celestial object.
     *
     * @return the type ("Star", "Planet", or "Moon")
     */
    public String getType() {
        return type;
    }

    /**
     * Returns the sensor data associated with this object.
     *
     * @return the SensorData object
     */
    public SensorData getData() {
        return data;
    }

    /**
     * Returns the list of child nodes of this object.
     *
     * @return a list of TreeNode children
     */
    public List<TreeNode> getChildren() {
        return children;
    }
}
