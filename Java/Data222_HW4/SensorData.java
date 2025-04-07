/**
 * Represents sensor data for a celestial object.
 */
public class SensorData {
    public double temperature;
    public double pressure;
    public double humidity;
    public double radiation;

    public SensorData(double temperature, double pressure, double humidity, double radiation) {
        this.temperature = temperature;
        this.pressure = pressure;
        this.humidity = humidity;
        this.radiation = radiation;
    }

    @Override
    public String toString() {
        return String.format("%.2f Kelvin, %.2f Pascals, %.2f%%, %.4f Sievert",
                temperature, pressure, humidity, radiation);
    }
}
