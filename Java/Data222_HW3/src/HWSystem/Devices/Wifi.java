package HWSystem.Devices;

import HWSystem.Protocols.Protocol;
import HWSystem.Protocols.SPI;
import HWSystem.Protocols.UART;

/**
 * Concrete class representing a Wi-Fi communication module.
 * This device supports both SPI and UART communication protocols.
 */
public class Wifi extends WirelessIO {

    /**
     * Constructs a Wifi device using the specified protocol.
     * Only SPI and UART are supported. If another protocol is provided,
     * an error message is shown and the protocol is set to null.
     *
     * @param protocol the communication protocol (must be SPI or UART)
     */
    public Wifi(Protocol protocol) {
        if (!(protocol instanceof SPI || protocol instanceof UART)) {
            System.err.println("Wifi only supports SPI and UART protocols.");
            this.protocol = null;
        } else {
            this.protocol = protocol;
            state = State.OFF;
        }
    }

    /**
     * Returns a string representation of the device.
     *
     * @return the name of the device
     */
    @Override
    public String toString() {
        return this.getName();
    }

    /**
     * Returns the communication protocol assigned to this device.
     *
     * @return the protocol (SPI or UART) or null if unsupported
     */
    @Override
    public Protocol getProtocol() {
        return this.protocol;
    }

    /**
     * Simulates sending data via Wi-Fi.
     *
     * @param dt the data to be sent
     */
    @Override
    public void sendData(String dt) {
        System.out.println(this.getName() + ": Sending \"" + dt + "\".");
    }

    /**
     * Simulates receiving data via Wi-Fi.
     *
     * @return a placeholder string representing received data
     */
    @Override
    public String recvData() {
        return this.getName() + ": Received \"Some Data\".";
    }

    /**
     * Turns on the Wi-Fi module.
     */
    @Override
    public void turnON() {
        System.out.println(this.getName() + ": Turning ON.");
        state = State.ON;
    }

    /**
     * Turns off the Wi-Fi module.
     */
    @Override
    public void turnOFF() {
        System.out.println(this.getName() + ": Turning OFF.");
        state = State.OFF;
    }

    /**
     * Returns the name of the Wi-Fi module.
     *
     * @return "Wifi"
     */
    @Override
    public String getName() {
        return "Wifi";
    }

    /**
     * Returns the current state of the Wi-Fi module.
     *
     * @return ON or OFF
     */
    @Override
    public State getState() {
        return state;
    }
}
