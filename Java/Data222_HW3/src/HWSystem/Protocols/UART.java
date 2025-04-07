package HWSystem.Protocols;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Stack;

/**
 * Implementation of the UART (Universal Asynchronous Receiver-Transmitter) protocol.
 * Simulates basic read and write operations and logs them to a file.
 */
public class UART implements Protocol {

    /** Port number used by this UART instance. */
    protected int portId;

    /** Directory path for storing UART log files. */
    protected String Directory;

    /** List of all executed UART commands. */
    private ArrayList<String> commands;

    /** Indicates whether the UART buffer is currently empty. */
    private boolean empty = true;

    /**
     * Constructs a new UART protocol instance.
     *
     * @param pID  the port ID
     * @param Dir  the directory for log files
     */
    public UART(int pID, String Dir) {
        this.commands = new ArrayList<>();
        commands.add("Port Opened.");
        this.portId = pID;
        this.Directory = Dir;

        File logDir = new File(Dir);
        if (!logDir.exists()) {
            logDir.mkdirs();
        }

        String fileName = getProtocolName() + "_" + this.portId + ".log";
        File file = new File(this.Directory, fileName);
        if (file.exists()) {
            file.delete();
        }
    }

    /**
     * Closes the UART connection and writes all recorded commands to the log file.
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
     * Returns the string representation of the protocol.
     *
     * @return "UART"
     */
    @Override
    public String toString() {
        return "UART";
    }

    /**
     * Checks if the UART buffer is empty.
     *
     * @return true if empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return empty;
    }

    /**
     * Sets the empty state of the UART buffer.
     *
     * @param val true to mark as empty, false otherwise
     */
    @Override
    public void setEmpty(boolean val) {
        empty = val;
    }

    /**
     * Returns the protocol name.
     *
     * @return "UART"
     */
    @Override
    public String getProtocolName() {
        return "UART";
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
     * Simulates a write operation and logs it.
     *
     * @param data the data to be written
     */
    @Override
    public void write(String data) {
        commands.add("Writing \"" + data + "\".");
    }

    /**
     * Logs a given operation to a file.
     * Uses a stack to reverse the order of previously written lines.
     *
     * @param operation the command or operation to be logged
     */
    private void PortFileAction(String operation) {
        File logDir = new File(this.Directory);
        if (!logDir.exists()) {
            logDir.mkdirs();
        }

        String fileName = getProtocolName() + "_" + this.portId + ".log";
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
