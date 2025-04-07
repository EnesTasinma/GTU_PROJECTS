package HWSystem.Devices;

/**
 * Abstract class representing an Inertial Measurement Unit (IMU) sensor.
 * Provides methods to retrieve acceleration and rotation data.
 */
public abstract class IMUSensor extends Sensor {

    /**
     * Returns the sensor type as a string.
     *
     * @return "IMUSensor "
     */
    @Override
    public String getSensType() {
        return "IMUSensor ";
    }

    /**
     * Converts IMU sensor data (acceleration and rotation) into a formatted string.
     *
     * @return formatted IMU data string (e.g., "Accel: 1.23, Rot: 4.56")
     */
    @Override
    public String data2String() {
        return String.format("Accel: %.2f, Rot: %.2f", getAccel(), getRot());
    }

    /**
     * Returns the current acceleration measured by the sensor.
     *
     * @return acceleration value
     */
    public abstract float getAccel();

    /**
     * Returns the current rotation value measured by the sensor.
     *
     * @return rotation value
     */
    public abstract float getRot();

    /**
     * Turns off the IMU sensor.
     */
    public abstract void turnOFF();

    /**
     * Turns on the IMU sensor.
     */
    public abstract void turnON();

    /**
     * Returns the name of the IMU sensor.
     *
     * @return the sensor name
     */
    public abstract String getName();

    /**
     * Returns the current state of the IMU sensor (e.g., ON, OFF).
     *
     * @return the sensor state
     */
    public abstract State getState();
}
