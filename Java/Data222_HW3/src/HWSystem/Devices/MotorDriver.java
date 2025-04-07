package HWSystem.Devices;

/**
 * Abstract class representing a motor driver device.
 * This class provides the basic structure for motor drivers,
 * including turning the motor on/off and setting its speed.
 */
public abstract class MotorDriver extends Device {

    /**
     * Returns the device type as a string.
     *
     * @return the device type, which is always "MotorDriver"
     */
    @Override
    public String getDevType() {
        return "MotorDriver";
    }

    /**
     * Turns off the motor. Implementation should define how the motor is deactivated.
     */
    public abstract void turnOFF();

    /**
     * Turns on the motor. Implementation should define how the motor is activated.
     */
    public abstract void turnON();

    /**
     * Returns the name of the motor driver.
     *
     * @return the name of the motor device
     */
    public abstract String getName();

    /**
     * Returns the current state of the motor (e.g., ON, OFF).
     *
     * @return the state of the motor
     */
    public abstract State getState();

    /**
     * Sets the speed of the motor.
     *
     * @param Sp the speed value to set for the motor
     */
    public abstract void setMotorSpeed(int Sp);
}
