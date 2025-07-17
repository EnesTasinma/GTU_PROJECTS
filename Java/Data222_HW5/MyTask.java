/**
 * Represents a task issued by a user.
 */
public class MyTask implements Comparable<MyTask> {
    private MyUser user;
    private Integer id;

    /**
     * Constructs a new task.
     *
     * Time Complexity O(1)
     * 
     * @param user The user who issued the task.
     * @param id The unique ID of the task.
     * 
     */
    public MyTask(MyUser user, Integer id) {
        this.user = user;
        this.id = id;
    }

    /**
     * Gets the user who issued the task.
     *
     * Time Complexity O(1)
     * 
     * @return User who issued the task.
     * 
     */
    public MyUser getUser() {
        return user;
    }

    /**
     * Gets the task ID.
     *
     * Time Complexity O(1)
     * 
     * @return Task ID.
     * 
     */
    public Integer getId() {
        return id;
    }

    /**
     * Returns a string representation of the task.
     *
     * Time Complexity O(1) – assuming user.getID() is O(1)
     * 
     * @return String format: "Task <id> User <userID>"
     * 
     */
    @Override
    public String toString() {
        return "Task " + id + " User " + user.getID();
    }

    /**
     * Compares two tasks based on user priority first,
     * then by task ID if priorities are equal.
     * 
     * Time Complexity O(1) – assuming user.getPriority() and id comparison are O(1)
     *
     * @param other The other task to compare.
     * @return Negative if this task has higher priority, positive otherwise.
     * 
     */
    @Override
    public int compareTo(MyTask other) {
        int userPriorityComparison = this.user.getPriority().compareTo(other.user.getPriority());
        if (userPriorityComparison != 0) {
            return userPriorityComparison;
        }
        return this.id.compareTo(other.id);
    }
}
