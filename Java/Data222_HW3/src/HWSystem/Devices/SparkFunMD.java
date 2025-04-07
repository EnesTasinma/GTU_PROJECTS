package HWSystem.Devices;

import HWSystem.Protocols.Protocol;
import HWSystem.Protocols.SPI;

/**
 * Concrete class representing the SparkFun Motor Driver.
 * This driver uses the SPI communication protocol to control motor operations.
 */
public class SparkFunMD extends MotorDriver {

    /**
     * Constructs a SparkFunMD motor driver using the specified protocol.
     * Only SPI is supported. If another protocol is passed,
     * an error message is printed and the protocol is set to null.
     *
     * @param protocol the communication protocol (must be SPI)
     */
    public SparkFunMD(Protocol protocol) {
        if (!(protocol instanceof SPI)) {
            System.err.println("SparkFunMD only supports SPI protocol.");
            this.protocol = null;
        } else {
            this.protocol = protocol;
            state = State.OFF;
        }
    }

    /**
     * Returns a string representation of the motor driver.
     *
     * @return the name of the driver
     */
    @Override
    public String toString() {
        return this.getName();
    }

    /**
     * Returns the communication protocol used by this driver.
     *
     * @return the protocol (SPI) or null if unsupported
     */
    @Override
    public Protocol getProtocol() {
        return this.protocol;
    }

    /**
     * Turns on the motor driver.
     */
    @Override
    public void turnON() {
        System.out.println(this.getName() + ": Turning ON.");
        state = State.ON;
    }

    /**
     * Turns off the motor driver.
     */
    @Override
    public void turnOFF() {
        System.out.println(this.getName() + ": Turning OFF.");
        state = State.OFF;
    }

    /**
     * Returns the name of the motor driver.
     *
     * @return "SparkFunMD"
     */
    @Override
    public String getName() {
        return "SparkFunMD";
    }

    /**
     * Returns the current state of the motor driver.
     *
     * @return ON or OFF
     */
    @Override
    public State getState() {
        return state;
    }

    /**
     * Sets the speed of the motor.
     *
     * @param Sp the desired speed value
     */
    @Override
    public void setMotorSpeed(int Sp) {
        if (protocol != null) {
            System.out.println(this.getName() + ": Setting speed to " + Sp + ".");
        } else {
            System.err.println("Protocol is not set for " + getName());
        }
    }
}
