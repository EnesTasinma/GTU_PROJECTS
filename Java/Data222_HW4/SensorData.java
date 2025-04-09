/**
 * Represents environmental sensor data for a celestial object.
 * Stores temperature, pressure, humidity, and radiation readings.
 */
public class SensorData {
    private double temperature;
    private double pressure;
    private double humidity;
    private double radiation;

    /**
     * Constructs a SensorData object with the given environmental values.
     *
     * @param temperature the temperature in Kelvin
     * @param pressure    the pressure in Pascals
     * @param humidity    the humidity percentage (0–100)
     * @param radiation   the radiation level in Sieverts
     */
    public SensorData(double temperature, double pressure, double humidity, double radiation) {
        this.temperature = temperature;
        this.pressure = pressure;
        this.humidity = humidity;
        this.radiation = radiation;
    }

    /**
     * Returns the temperature value.
     *
     * @return temperature in Kelvin
     */
    public double getTemperature() {
        return temperature;
    }

    /**
     * Returns the pressure value.
     *
     * @return pressure in Pascals
     */
    public double getPressure() {
        return pressure;
    }

    /**
     * Returns the humidity value.
     *
     * @return humidity as a percentage (0–100)
     */
    public double getHumidity() {
        return humidity;
    }

    /**
     * Returns the radiation level.
     *
     * @return radiation in Sieverts
     */
    public double getRadiation() {
        return radiation;
    }

    /**
     * Returns a formatted string representing the sensor data.
     *
     * @return formatted string with all sensor values
     */
    @Override
    public String toString() {
        return String.format("%.2f Kelvin, %.2f Pascals, %.2f%% Humidity, %.4f Sievert",
                temperature, pressure, humidity, radiation);
    }
}
