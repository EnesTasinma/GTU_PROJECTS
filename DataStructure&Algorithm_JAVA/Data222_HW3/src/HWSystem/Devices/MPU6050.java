package HWSystem.Devices;

import HWSystem.Protocols.I2C;
import HWSystem.Protocols.Protocol;

/**
 * Concrete class representing the MPU6050 IMU sensor.
 * This sensor provides acceleration and rotation data
 * and only supports the I2C communication protocol.
 */
public class MPU6050 extends IMUSensor {

    /**
     * Constructs an MPU6050 sensor using the specified protocol.
     * Only I2C is supported. If another protocol is passed,
     * an error message is printed and the protocol is set to null.
     *
     * @param protocol the communication protocol (must be I2C)
     */
    public MPU6050(Protocol protocol) {
        if (!(protocol instanceof I2C)) {
            System.err.println("MPU6050 only supports I2C protocol.");
            this.protocol = null;
        } else {
            this.protocol = protocol;
            state = State.OFF;
        }
    }

    /**
     * Returns a string representation of the MPU6050 sensor.
     *
     * @return the name of the sensor
     */
    @Override
    public String toString() {
        return this.getName();
    }

    /**
     * Returns the communication protocol used by the sensor.
     *
     * @return the protocol (I2C) or null if unsupported
     */
    @Override
    public Protocol getProtocol() {
        return this.protocol;
    }

    /**
     * Retrieves and returns the acceleration value from the sensor.
     * Simulates reading via the communication protocol.
     *
     * @return acceleration value (e.g., 1.00f)
     */
    @Override
    public float getAccel() {
        protocol.read();
        return 1.00f;
    }

    /**
     * Retrieves and returns the rotation value from the sensor.
     * Simulates reading via the communication protocol.
     *
     * @return rotation value (e.g., 0.50f)
     */
    @Override
    public float getRot() {
        protocol.read();
        return 0.50f;
    }

    /**
     * Turns on the MPU6050 sensor.
     */
    @Override
    public void turnON() {
        System.out.println(this.getName() + ": Turning ON.");
        state = State.ON;
    }

    /**
     * Turns off the MPU6050 sensor.
     */
    @Override
    public void turnOFF() {
        System.out.println(this.getName() + ": Turning OFF.");
        state = State.OFF;
    }

    /**
     * Returns the name of the sensor.
     *
     * @return "MPU6050"
     */
    @Override
    public String getName() {
        return "MPU6050";
    }

    /**
     * Returns the current state of the sensor.
     *
     * @return ON or OFF
     */
    @Override
    public State getState() {
        return this.state;
    }
}
