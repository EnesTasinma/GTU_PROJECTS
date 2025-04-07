package HWSystem.Protocols;

/**
 * Interface representing a generic communication protocol.
 * All specific protocol implementations (I2C, SPI, UART, etc.)
 * must implement this interface to provide common behavior.
 */
public interface Protocol {

    /**
     * Returns the name of the protocol.
     *
     * @return protocol name
     */
    String getProtocolName();

    /**
     * Reads data from the protocol.
     *
     * @return the read data as a string
     */
    String read();

    /**
     * Writes data to the protocol.
     *
     * @param data the data to write
     */
    void write(String data);

    /**
     * Checks whether the protocol buffer is empty.
     *
     * @return true if empty, false otherwise
     */
    boolean isEmpty();

    /**
     * Sets the protocol's empty status.
     *
     * @param val true if empty, false otherwise
     */
    void setEmpty(boolean val);

    /**
     * Closes the communication port and performs final actions such as logging.
     */
    void close();
}
