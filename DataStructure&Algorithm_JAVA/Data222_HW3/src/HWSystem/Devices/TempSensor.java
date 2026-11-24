package HWSystem.Devices;

/**
 * Abstract class representing a temperature sensor.
 * Extends the generic Sensor class and adds temperature-specific functionality.
 */
public abstract class TempSensor extends Sensor {

    /**
     * Returns the sensor type as a string.
     *
     * @return "TempSensor "
     */
    @Override
    public String getSensType() {
        return "TempSensor ";
    }

    /**
     * Converts the temperature value to a formatted string.
     *
     * @return the temperature reading as a formatted string (e.g., "Temp: 23.45C.")
     */
    @Override
    public String data2String() {
        return String.format("Temp: %.2fC.", getTemp());
    }

    /**
     * Returns the current temperature value measured by the sensor.
     *
     * @return the temperature in Celsius
     */
    public abstract float getTemp();

    /**
     * Turns off the temperature sensor.
     */
    public abstract void turnOFF();

    /**
     * Turns on the temperature sensor.
     */
    public abstract void turnON();

    /**
     * Returns the name of the temperature sensor.
     *
     * @return the sensor name
     */
    public abstract String getName();

    /**
     * Returns the current state of the temperature sensor (e.g., ON, OFF).
     *
     * @return the sensor state
     */
    public abstract State getState();
}
