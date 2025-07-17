import java.io.*;
import java.util.*;

/**
 * Main class for the Task Manager.
 * Reads users and tasks, then executes tasks according to user priorities.
 *
 * Time complexity:
 * - Reading users: O(u), where u is the number of users (lines in config file)
 * - Reading tasks: O(t * log t), where t is the number of tasks
 * - Executing tasks: O(t * log t), due to heap poll operations
 */
public class Main {
    /**
     * Program entry point.
     *
     * Time Complexity O(u + t log t)
     * 
     * @param args Command line arguments (expects config file path).
     * 
     * u: number of users (lines in config file)
     * t: number of tasks entered from input
     */
    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Error: Configuration file path must be provided as an argument.");
            return;
        }

        String configFilePath = args[0];
        ArrayList<MyUser> users = new ArrayList<>();
        MyPriorityQueue<MyTask> taskQueue = new MyHeap<>();

        // Read users
        try (BufferedReader br = new BufferedReader(new FileReader(configFilePath))) {
            String line;
            int userId = 0;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    try {
                        Integer priority = Integer.parseInt(line);
                        users.add(new MyUser(userId, priority));
                        userId++;
                    } catch (NumberFormatException e) {
                        System.err.println("Error: Invalid number format in config file.");
                        return;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error: Could not read the configuration file.");
            return;
        }

        // Read tasks
        Scanner scanner = new Scanner(System.in);
        int taskId = 0;
        while (scanner.hasNextLine()) {
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("execute")) {
                break;
            }

            try {
                int userId = Integer.parseInt(input);
                if (userId < 0 || userId >= users.size()) {
                    System.err.println("Error: Invalid user ID: " + userId);
                    continue;
                }
                MyTask task = new MyTask(users.get(userId), taskId);
                taskQueue.add(task);
                taskId++;
            } catch (NumberFormatException e) {
                System.err.println("Error: Invalid input. Please enter a valid user ID or 'execute'.");
            }
        }

        // Execute tasks
        while (!taskQueue.isEmpty()) {
            System.out.println(taskQueue.poll());
        }
    }
}
