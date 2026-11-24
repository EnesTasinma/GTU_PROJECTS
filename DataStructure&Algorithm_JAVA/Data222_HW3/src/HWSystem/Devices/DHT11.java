package HWSystem.Devices;

import HWSystem.Protocols.OneWire;
import HWSystem.Protocols.Protocol;

/**
 * Concrete class representing the DHT11 temperature sensor.
 * This sensor only supports the OneWire protocol.
 */
public class DHT11 extends TempSensor {

    /**
     * Constructs a DHT11 sensor using the specified protocol.
     * Only OneWire is supported. If another protocol is passed,
     * an error message is printed and the protocol is set to null.
     *
     * @param protocol the communication protocol (must be OneWire)
     */
    public DHT11(Protocol protocol) {
        if (!(protocol instanceof OneWire)) {
            System.err.println("DHT11 supports only OneWire protocol.");
            this.protocol = null;
        } else {
            this.protocol = protocol;
            state = State.OFF;
        }
    }

    /**
     * Returns the string representation of the DHT11 sensor.
     *
     * @return the sensor's name
     */
    @Override
    public String toString() {
        return this.getName();
    }

    /**
     * Returns the communication protocol assigned to this sensor.
     *
     * @return the protocol (OneWire) or null if invalid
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
     * Turns on the DHT11 sensor.
     */
    @Override
    public void turnON() {
        System.out.println(this.getName() + ": Turning ON.");
        state = State.ON;
    }

    /**
     * Turns off the DHT11 sensor.
     */
    @Override
    public void turnOFF() {
        System.out.println(this.getName() + ": Turning OFF.");
        state = State.OFF;
    }

    /**
     * Returns the name of the sensor.
     *
     * @return "DHT11"
     */
    @Override
    public String getName() {
        return "DHT11";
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
