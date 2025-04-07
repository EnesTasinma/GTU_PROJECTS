package HWSystem.Devices;

/**
 * Abstract class representing a wireless input/output device.
 * Provides methods for sending and receiving data wirelessly.
 */
public abstract class WirelessIO extends Device {

    /**
     * Returns the device type as a string.
     *
     * @return the device type, which is always "WirelessIO"
     */
    @Override
    public String getDevType() {
        return "WirelessIO";
    }

    /**
     * Sends data wirelessly.
     *
     * @param dt the data to be sent
     */
    public abstract void sendData(String dt);

    /**
     * Receives data wirelessly.
     *
     * @return the received data as a string
     */
    public abstract String recvData();

    /**
     * Turns off the wireless device.
     */
    public abstract void turnOFF();

    /**
     * Turns on the wireless device.
     */
    public abstract void turnON();

    /**
     * Returns the name of the wireless device.
     *
     * @return the device name
     */
    public abstract String getName();

    /**
     * Returns the current state of the wireless device (e.g., ON, OFF).
     *
     * @return the device state
     */
    public abstract State getState();
}
