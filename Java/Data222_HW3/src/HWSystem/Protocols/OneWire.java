package HWSystem.Protocols;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Stack;

/**
 * Implementation of the OneWire communication protocol.
 * Simulates basic read/write operations and logs them to a file.
 */
public class OneWire implements Protocol {

    /** Indicates whether the protocol is currently empty. */
    private boolean empty = true;

    /** Directory path where the log files will be saved. */
    protected String Directory;

    /** ID of the communication port used. */
    protected int portId;

    /** List of commands executed on the protocol. */
    private ArrayList<String> commands;

    /**
     * Constructs a new OneWire protocol instance.
     *
     * @param pID  the port ID used
     * @param Dir  the directory to store log files
     */
    public OneWire(int pID, String Dir) {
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
     * @return "OneWire"
     */
    @Override
    public String toString() {
        return "OneWire";
    }

    /**
     * Checks whether the protocol buffer is empty.
     *
     * @return true if empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return empty;
    }

    /**
     * Sets the empty status of the protocol buffer.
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
     * @return "OneWire"
     */
    @Override
    public String getProtocolName() {
        return "OneWire";
    }

    /**
     * Simulates a read operation and logs it.
     *
     * @return "Reading."
     */
    @Override
    public String read() {
        commands.add("Reading.");
        return "Reading.";
    }

    /**
     * Simulates a write operation and logs the data.
     *
     * @param data the data to write
     */
    @Override
    public void write(String data) {
        commands.add("Writing \"" + data + "\".");
    }

    /**
     * Writes a specific operation to the log file.
     * Reads previous logs and writes in reverse order using a stack.
     *
     * @param operation the operation to log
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
