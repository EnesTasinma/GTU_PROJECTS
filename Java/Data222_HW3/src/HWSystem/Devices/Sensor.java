package HWSystem.Devices;

public abstract class Sensor extends Device {


    @Override
    public String getDevType(){
        return getSensType() + "Sensor";
    }
    
    public abstract String getSensType();
    public abstract String data2String();

    public abstract void turnOFF();
    public abstract void turnON();
    public abstract String getName();
    public abstract State getState();
} 