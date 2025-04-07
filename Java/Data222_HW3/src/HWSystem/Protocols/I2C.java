package HWSystem.Protocols;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Stack;

/**
 * Implementation of the I2C communication protocol.
 * Handles basic read/write operations and logs all actions to a file
 * specific to the port and protocol.
 */
public class I2C implements Protocol {

    /** Port number associated with this I2C instance. */
    protected int portId;

    /** Directory where log files are stored. */
    protected String Directory;

    /** List of all commands issued to the protocol. */
    private ArrayList<String> commands;

    /** Indicates whether the protocol buffer is empty. */
    private boolean empty = true;

    /**
     * Constructs a new I2C protocol instance.
     *
     * @param pID  the port ID
     * @param Dir  the directory path for logging
     */
    public I2C(int pID, String Dir) {
        this.commands = new ArrayList<>();
        commands.add("Port Opened.");
        this.portId = pID;
        this.Directory = Dir;

        File logDir = new File(Dir);
        if (!logDir.exists()) {
            logDir.mkdirs();
        }

        String protocolLabel = this.getProtocolName();
        String fileName = protocolLabel + "_" + this.portId + ".log";
        File file = new File(this.Directory, fileName);
        if (file.exists()) {
            file.delete();
        }
    }

    /**
     * Writes all recorded operations to the log file and closes the connection.
     */
    @Override
    public void close() {
        Iterator<String> commandIterator = commands.iterator();
        while (commandIterator.hasNext()) {
            String action = commandIterator.next();
            PortFileAction(action);
        }
    }

    /**
     * Returns the protocol name.
     *
     * @return "I2C"
     */
    @Override
    public String toString() {
        return "I2C";
    }

    /**
     * Checks whether the protocol is empty.
     *
     * @return true if empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return empty;
    }

    /**
     * Sets the protocol's empty state.
     *
     * @param val true if empty, false otherwise
     */
    @Override
    public void setEmpty(boolean val) {
        empty = val;
    }

    /**
     * Returns the name of the protocol.
     *
     * @return "I2C"
     */
    @Override
    public String getProtocolName() {
        return "I2C";
    }

    /**
     * Simulates a read operation and logs it.
     *
     * @return a string indicating the operation
     */
    @Override
    public String read() {
        commands.add("Reading.");
        return "Reading.";
    }

    /**
     * Simulates a write operation and logs it.
     *
     * @param data the data to write
     */
    @Override
    public void write(String data) {
        commands.add("Writing \"" + data + "\".");
    }

    /**
     * Writes a specific operation to the appropriate log file.
     * Maintains previous log content in reverse order using a stack.
     *
     * @param operation the operation string to log
     */
    private void PortFileAction(String operation) {
        File logDir = new File(this.Directory);
        if (!logDir.exists()) {
            logDir.mkdirs();
        }

        String protocolLabel = this.getProtocolName();
        String fileName = protocolLabel + "_" + this.portId + ".log";
        File file = new File(this.Directory, fileName);

        try {
            file.createNewFile();
        } catch (IOException e) {
            System.err.println(fileName + " cannot be created: " + e.getMessage());
        }

        Stack<String> actionStack = new Stack<>();
        actionStack.push(operation);

        if (file.exists()) {
            try (Scanner reader = new Scanner(file)) {
                while (reader.hasNextLine()) {
                    actionStack.push(reader.nextLine());
                }
            } catch (IOException ex) {
                System.err.println("Error reading log file: " + ex.getMessage());
                return;
            }
        }

        try (FileWriter output = new FileWriter(file)) {
            Iterator<String> itr = actionStack.iterator();
            while (itr.hasNext()) {
                output.write(itr.next() + "\n");
            }
        } catch (IOException ex) {
            System.err.println("Error writing to log file: " + ex.getMessage());
        }
    }
}
