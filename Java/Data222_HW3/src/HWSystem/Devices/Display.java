package HWSystem.Devices;

public abstract class Display extends Device {

    @Override
    public String getDevType(){
        return "Display";
    }

    public abstract void printData(String Dt);

    public abstract void turnOFF();
    public abstract void turnON();
    public abstract String getName();
    public abstract State getState();
    
}
