package HWSystem.Devices;

import HWSystem.Protocols.Protocol;

/**
 * Abstract base class representing a generic device in the hardware system.
 * Each device is associated with a communication protocol and has a unique device ID and port ID.
 */
public abstract class Device {

    /** Current state of the device (e.g., ON, OFF). */
    protected State state;

    /** Communication protocol used by the device. */
    protected Protocol protocol;

    /** The ID of the port to which the device is connected. */
    protected int portID;

    /** The unique ID of the device. */
    protected int devID;

    /**
     * Sets the port ID for the device.
     *
     * @param pID the port ID to assign
     */
    public void setPortID(int pID) {
        this.portID = pID;
    }

    /**
     * Sets the device ID.
     *
     * @param dID the device ID to assign
     */
    public void setDevID(int dID) {
        this.devID = dID;
    }

    /**
     * Returns the port ID of the device.
     *
     * @return the port ID
     */
    public int getPortID() {
        return this.portID;
    }

    /**
     * Returns the device ID.
     *
     * @return the device ID
     */
    public int getDevID() {
        return this.devID;
    }

    /**
     * Returns the communication protocol associated with this device.
     *
     * @return the protocol implementation used by the device
     */
    public abstract Protocol getProtocol();

    /**
     * Turns off the device. Implementation depends on specific device behavior.
     */
    public abstract void turnOFF();

    /**
     * Turns on the device. Implementation depends on specific device behavior.
     */
    public abstract void turnON();

    /**
     * Returns the name of the device.
     *
     * @return the device name
     */
    public abstract String getName();

    /**
     * Returns the type of the device (e.g., Sensor, Actuator).
     *
     * @return the device type
     */
    public abstract String getDevType();

    /**
     * Returns the current state of the device.
     *
     * @return the device state
     */
    public abstract State getState();

}
