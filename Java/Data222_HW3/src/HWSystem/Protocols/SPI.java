package HWSystem.Protocols;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Stack;

/**
 * Implementation of the SPI (Serial Peripheral Interface) communication protocol.
 * Handles read and write operations with logging support for tracing communication.
 */
public class SPI implements Protocol {

    /** ID of the communication port assigned to this instance. */
    protected int portId;

    /** Directory path for storing log files. */
    protected String Directory;

    /** List of command strings recorded during protocol use. */
    private ArrayList<String> commands;

    /** Indicates whether the protocol buffer is currently empty. */
    private boolean empty = true;

    /**
     * Constructs a new SPI protocol instance.
     *
     * @param pID  the port number
     * @param Dir  the directory to store logs in
     */
    public SPI(int pID, String Dir) {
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
     * Closes the SPI connection and logs all recorded actions.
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
     * @return "SPI"
     */
    @Override
    public String toString() {
        return "SPI";
    }

    /**
     * Checks whether the SPI protocol buffer is empty.
     *
     * @return true if empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return this.empty;
    }

    /**
     * Sets the empty state of the protocol buffer.
     *
     * @param val true if buffer is empty, false otherwise
     */
    @Override
    public void setEmpty(boolean val) {
        this.empty = val;
    }

    /**
     * Returns the name of the protocol.
     *
     * @return "SPI"
     */
    @Override
    public String getProtocolName() {
        return "SPI";
    }

    /**
     * Simulates a read operation and records it to the command list.
     *
     * @return "Reading."
     */
    @Override
    public String read() {
        commands.add("Reading.");
        return "Reading.";
    }

    /**
     * Simulates a write operation and records it to the command list.
     *
     * @param data the data to write
     */
    @Override
    public void write(String data) {
        commands.add("Writing \"" + data + "\".");
    }

    /**
     * Writes the given operation to the protocol-specific log file.
     * Maintains reverse log order using a stack structure.
     *
     * @param operation the operation string to log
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
