/**
 * Represents a user with an ID and a priority value.
 */
public class MyUser {
    private Integer id;
    private Integer priority;

    /**
     * Constructs a new user.
     *
     * @param id The user's ID.
     * @param priority The user's priority (lower means higher importance).
     */
    public MyUser(Integer id, Integer priority) {
        this.id = id;
        this.priority = priority;
    }

    /**
     * Gets the user's priority.
     *
     * Time Complexity O(1)
     * 
     * @return User priority.
     * 
     */
    public Integer getID() {
        return this.id;
    }

    /**
     * Gets the user's priority.
     *
     * Time Complexity O(1)
     * 
     * @return User priority.
     * 
     */
    public Integer getPriority() {
        return this.priority;
    }
}
