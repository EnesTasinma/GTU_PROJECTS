package HWSystem.Devices;

/**
 * Abstract class representing a display device.
 * This class defines the core behavior of any output display,
 * such as turning it on/off and printing data.
 */
public abstract class Display extends Device {

    /**
     * Returns the device type as a string.
     *
     * @return the device type, which is always "Display"
     */
    @Override
    public String getDevType() {
        return "Display";
    }

    /**
     * Displays the given data on the screen.
     *
     * @param Dt the data to display
     */
    public abstract void printData(String Dt);

    /**
     * Turns off the display device.
     */
    public abstract void turnOFF();

    /**
     * Turns on the display device.
     */
    public abstract void turnON();

    /**
     * Returns the name of the display.
     *
     * @return the display name
     */
    public abstract String getName();

    /**
     * Returns the current state of the display (e.g., ON, OFF).
     *
     * @return the display state
     */
    public abstract State getState();
}
