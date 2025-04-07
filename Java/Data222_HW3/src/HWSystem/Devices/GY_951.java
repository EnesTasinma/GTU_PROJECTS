package HWSystem.Devices;

import HWSystem.Protocols.Protocol;
import HWSystem.Protocols.SPI;
import HWSystem.Protocols.UART;

/**
 * Concrete class representing the GY_951 IMU sensor.
 * This sensor supports both SPI and UART communication protocols.
 */
public class GY_951 extends IMUSensor {

    /**
     * Constructs a GY_951 sensor using the specified protocol.
     * Only SPI and UART are supported. If another protocol is passed,
     * an error is printed and the protocol is set to null.
     *
     * @param protocol the communication protocol (SPI or UART)
     */
    public GY_951(Protocol protocol) {
        if (!(protocol instanceof SPI || protocol instanceof UART)) {
            System.err.println("GY_951 only supports SPI and UART protocols.");
            this.protocol = null;
        } else {
            this.protocol = protocol;
            state = State.OFF;
        }
    }

    /**
     * Returns a string representation of the sensor.
     *
     * @return the name of the sensor
     */
    @Override
    public String toString() {
        return this.getName();
    }

    /**
     * Returns the communication protocol assigned to this sensor.
     *
     * @return the protocol (SPI or UART) or null if unsupported
     */
    @Override
    public Protocol getProtocol() {
        return this.protocol;
    }

    /**
     * Returns the current acceleration measured by the sensor.
     *
     * @return acceleration value (e.g., 1.00f)
     */
    @Override
    public float getAccel() {
        return 1.00f;
    }

    /**
     * Returns the current rotation measured by the sensor.
     *
     * @return rotation value (e.g., 0.50f)
     */
    @Override
    public float getRot() {
        return 0.50f;
    }

    /**
     * Turns on the sensor.
     */
    @Override
    public void turnON() {
        System.out.println(this.getName() + ": Turning ON.");
        state = State.ON;
    }

    /**
     * Turns off the sensor.
     */
    @Override
    public void turnOFF() {
        System.out.println(this.getName() + ": Turning OFF.");
        state = State.OFF;
    }

    /**
     * Returns the name of the sensor.
     *
     * @return "GY_951"
     */
    @Override
    public String getName() {
        return "GY_951";
    }

    /**
     * Returns the current state of the sensor.
     *
     * @return ON or OFF
     */
    @Override
    public State getState() {
        return state;
    }
}
