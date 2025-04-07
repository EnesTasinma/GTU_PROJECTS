import java.util.ArrayList;
import java.util.List;

/**
 * Represents a node in the planetary system tree.
 */
public class TreeNode {
    public String name;
    public String type; // Star, Planet, Moon
    public SensorData data;
    public TreeNode parent;
    public List<TreeNode> children;

    public TreeNode(String name, String type, SensorData data) {
        this.name = name;
        this.type = type;
        this.data = data;
        this.children = new ArrayList<>();
        this.parent = null;
    }

    public void addChild(TreeNode child) {
        child.parent = this;
        this.children.add(child);
    }
}
