package HWSystem.Devices;

import HWSystem.Protocols.I2C;
import HWSystem.Protocols.Protocol;
import HWSystem.Protocols.SPI;

/**
 * Concrete class representing the BME280 temperature sensor.
 * This sensor supports I2C and SPI communication protocols.
 */
public class BME280 extends TempSensor {

    /**
     * Constructs a BME280 sensor with the specified protocol.
     * Only I2C and SPI are supported. If an unsupported protocol is provided,
     * an error is printed and the protocol is set to null.
     *
     * @param protocol the communication protocol to use (I2C or SPI)
     */
    public BME280(Protocol protocol) {
        if (!(protocol instanceof I2C || protocol instanceof SPI)) {
            System.err.println("BME280 only supports I2C and SPI protocols");
            this.protocol = null;
        } else {
            this.protocol = protocol;
            state = State.OFF;
        }
    }

    /**
     * Returns a string representation of the BME280 sensor.
     *
     * @return the sensor's name
     */
    @Override
    public String toString() {
        return this.getName();
    }

    /**
     * Returns the communication protocol used by this sensor.
     *
     * @return the assigned protocol or null if unsupported
     */
    @Override
    public Protocol getProtocol() {
        return this.protocol;
    }

    /**
     * Returns the current temperature value measured by the sensor.
     *
     * @return fixed temperature value (e.g., 24.00°C)
     */
    @Override
    public float getTemp() {
        return 24.00f;
    }

    /**
     * Turns on the BME280 sensor.
     */
    @Override
    public void turnON() {
        System.out.println(this.getName() + ": Turning ON.");
        state = State.ON;
    }

    /**
     * Turns off the BME280 sensor.
     */
    @Override
    public void turnOFF() {
        System.out.println(this.getName() + ": Turning OFF.");
        state = State.OFF;
    }

    /**
     * Returns the name of the sensor.
     *
     * @return "BME280"
     */
    @Override
    public String getName() {
        return "BME280";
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
