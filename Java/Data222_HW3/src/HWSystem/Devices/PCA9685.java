package HWSystem.Devices;

import HWSystem.Protocols.I2C;
import HWSystem.Protocols.Protocol;

/**
 * Concrete class representing the PCA9685 motor driver.
 * This driver only supports the I2C communication protocol and can control motor speed.
 */
public class PCA9685 extends MotorDriver {

    /**
     * Constructs a PCA9685 motor driver with the specified protocol.
     * Only I2C is supported. If another protocol is passed,
     * an error message is printed and the protocol is set to null.
     *
     * @param protocol the communication protocol (must be I2C)
     */
    public PCA9685(Protocol protocol) {
        if (!(protocol instanceof I2C)) {
            System.err.println("PCA9685 only supports I2C protocol.");
            this.protocol = null;
        } else {
            this.protocol = protocol;
            state = State.OFF;
        }
    }

    /**
     * Returns a string representation of the motor driver.
     *
     * @return the name of the motor driver
     */
    @Override
    public String toString() {
        return this.getName();
    }

    /**
     * Returns the communication protocol used by this driver.
     *
     * @return the protocol (I2C) or null if unsupported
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
     * @return "PCA9685"
     */
    @Override
    public String getName() {
        return "PCA9685";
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
