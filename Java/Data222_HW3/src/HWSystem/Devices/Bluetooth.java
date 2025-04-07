package HWSystem.Devices;

import HWSystem.Protocols.Protocol;
import HWSystem.Protocols.UART;

/**
 * Concrete class representing a Bluetooth wireless device.
 * This device only supports the UART protocol for communication.
 */
public class Bluetooth extends WirelessIO {

    /**
     * Constructs a Bluetooth device with the given protocol.
     * If the protocol is not an instance of UART, it sets the protocol to null and shows an error.
     *
     * @param protocol the communication protocol (must be UART)
     */
    public Bluetooth(Protocol protocol) {
        if (!(protocol instanceof UART)) {
            System.err.println("Bluetooth only supports UART protocol.");
            this.protocol = null;
        } else {
            this.protocol = protocol;
            state = State.OFF;
        }
    }

    /**
     * Returns the string representation of the Bluetooth device.
     *
     * @return device name
     */
    @Override
    public String toString() {
        return this.getName();
    }

    /**
     * Returns the communication protocol used by this device.
     *
     * @return the protocol (UART) or null if invalid
     */
    @Override
    public Protocol getProtocol() {
        return this.protocol;
    }

    /**
     * Simulates sending data over Bluetooth.
     *
     * @param dt the data to send
     */
    @Override
    public void sendData(String dt) {
        System.out.println(this.getName() + ": Sending \"" + dt + "\".");
    }

    /**
     * Simulates receiving data over Bluetooth.
     *
     * @return received data as a string
     */
    @Override
    public String recvData() {
        return this.getName() + ": Received \"Some Data\".";
    }

    /**
     * Turns on the Bluetooth device.
     */
    @Override
    public void turnON() {
        System.out.println(this.getName() + ": Turning ON.");
        state = State.ON;
    }

    /**
     * Turns off the Bluetooth device.
     */
    @Override
    public void turnOFF() {
        System.out.println(this.getName() + ": Turning OFF.");
        state = State.OFF;
    }

    /**
     * Returns the name of the device.
     *
     * @return "Bluetooth"
     */
    @Override
    public String getName() {
        return "Bluetooth";
    }

    /**
     * Returns the current state of the device (ON or OFF).
     *
     * @return the current state
     */
    @Override
    public State getState() {
        return state;
    }
}
