package Data222_HW1.System.Devices;

public abstract class MotorDriver extends Devices {
    @Override
    public String getDevType(){
        return "MotorDriver";
    }

    public abstract void turnOFF();
    public abstract void turnON();
    public abstract String getName();
    public abstract State getState();
    public abstract void setMotorSpeed(int Sp);
}
