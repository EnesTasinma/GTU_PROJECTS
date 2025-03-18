package Data222_HW1.System.Devices;

public abstract class IMUSensor extends Sensor {
    
    @Override
    public  String getSensType(){
        return "IMUSensor ";
    }

    @Override
    public String data2String(){
        return String.format("Acceleration: %.2f m/s, Rotation: %.2f degrees/sec", getAccel(), getRot());
    }

    public abstract float getAccel();
    public abstract float getRot();

    public abstract void turnOFF();
    public abstract void turnON();
    public abstract String getName();
    public abstract State getState();
}
