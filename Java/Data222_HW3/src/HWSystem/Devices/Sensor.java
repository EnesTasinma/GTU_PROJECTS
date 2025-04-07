package HWSystem.Devices;

/**
 * Abstract class representing a sensor device.
 * This class defines the core functionality of any sensor,
 * including identifying the sensor type and converting data to string.
 */
public abstract class Sensor extends Device {

    /**
     * Returns the device type as a string, composed of the sensor type and "Sensor".
     *
     * @return the device type, e.g., "TempSensor", "LightSensor"
     */
    @Override
    public String getDevType() {
        return getSensType() + "Sensor";
    }

    /**
     * Returns the specific type of the sensor.
     * For example, "Temp", "Light", etc.
     *
     * @return the sensor type
     */
    public abstract String getSensType();

    /**
     * Converts the current sensor data to a string representation.
     *
     * @return string form of the sensor data
     */
    public abstract String data2String();

    /**
     * Turns off the sensor.
     */
    public abstract void turnOFF();

    /**
     * Turns on the sensor.
     */
    public abstract void turnON();

    /**
     * Returns the name of the sensor.
     *
     * @return the sensor name
     */
    public abstract String getName();

    /**
     * Returns the current state of the sensor (e.g., ON, OFF).
     *
     * @return the sensor state
     */
    public abstract State getState();
}
