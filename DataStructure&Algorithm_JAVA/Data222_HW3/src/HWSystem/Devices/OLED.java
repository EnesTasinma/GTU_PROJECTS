package HWSystem.Devices;

import HWSystem.Protocols.Protocol;
import HWSystem.Protocols.SPI;

/**
 * Concrete class representing an OLED display.
 * This display device only supports the SPI communication protocol.
 */
public class OLED extends Display {

    /**
     * Constructs an OLED display using the specified protocol.
     * Only SPI is supported. If another protocol is passed,
     * an error message is printed and the protocol is set to null.
     *
     * @param protocol the communication protocol (must be SPI)
     */
    public OLED(Protocol protocol) {
        if (!(protocol instanceof SPI)) {
            System.err.println("OLED only supports SPI protocol.");
            this.protocol = null;
        } else {
            this.protocol = protocol;
            state = State.OFF;
        }
    }

    /**
     * Returns a string representation of the OLED display.
     *
     * @return the name of the display
     */
    @Override
    public String toString() {
        return this.getName();
    }

    /**
     * Returns the communication protocol assigned to this display.
     *
     * @return the protocol (SPI) or null if unsupported
     */
    @Override
    public Protocol getProtocol() {
        return this.protocol;
    }

    /**
     * Prints the specified data to the OLED screen.
     *
     * @param Dt the data to display
     */
    @Override
    public void printData(String Dt) {
        System.out.println(this.getName() + ": Printing \"" + Dt + "\".");
    }

    /**
     * Turns on the OLED display.
     */
    @Override
    public void turnON() {
        System.out.println(this.getName() + ": Turning ON.");
        state = State.ON;
    }

    /**
     * Turns off the OLED display.
     */
    @Override
    public void turnOFF() {
        System.out.println(this.getName() + ": Turning OFF.");
        state = State.OFF;
    }

    /**
     * Returns the name of the OLED display.
     *
     * @return "OLED"
     */
    @Override
    public String getName() {
        return "OLED";
    }

    /**
     * Returns the current state of the OLED display.
     *
     * @return ON or OFF
     */
    @Override
    public State getState() {
        return state;
    }
}
