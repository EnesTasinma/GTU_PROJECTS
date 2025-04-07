package HWSystem.Devices;

import HWSystem.Protocols.I2C;
import HWSystem.Protocols.Protocol;

/**
 * Concrete class representing an LCD display.
 * This display device only supports the I2C communication protocol.
 */
public class LCD extends Display {

    /**
     * Constructs an LCD display using the specified protocol.
     * Only I2C is supported. If another protocol is passed,
     * an error message is printed and the protocol is set to null.
     *
     * @param protocol the communication protocol (must be I2C)
     */
    public LCD(Protocol protocol) {
        if (!(protocol instanceof I2C)) {
            System.err.println("LCD only supports I2C protocol.");
            this.protocol = null;
        } else {
            this.protocol = protocol;
            state = State.OFF;
        }
    }

    /**
     * Returns a string representation of the LCD.
     *
     * @return the device's name
     */
    @Override
    public String toString() {
        return this.getName();
    }

    /**
     * Returns the communication protocol assigned to this display.
     *
     * @return the protocol (I2C) or null if unsupported
     */
    @Override
    public Protocol getProtocol() {
        return this.protocol;
    }

    /**
     * Prints the specified data to the LCD screen.
     *
     * @param Dt the data to display
     */
    @Override
    public void printData(String Dt) {
        System.out.println(this.getName() + ": Printing \"" + Dt + "\".");
    }

    /**
     * Turns on the LCD display.
     */
    @Override
    public void turnON() {
        System.out.println(this.getName() + ": Turning ON.");
        state = State.ON;
    }

    /**
     * Turns off the LCD display.
     */
    @Override
    public void turnOFF() {
        System.out.println(this.getName() + ": Turning OFF.");
        state = State.OFF;
    }

    /**
     * Returns the name of the display.
     *
     * @return "LCD"
     */
    @Override
    public String getName() {
        return "LCD";
    }

    /**
     * Returns the current state of the LCD display.
     *
     * @return ON or OFF
     */
    @Override
    public State getState() {
        return this.state;
    }
}
