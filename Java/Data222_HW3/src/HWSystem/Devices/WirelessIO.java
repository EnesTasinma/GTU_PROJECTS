package HWSystem.Devices;

public abstract class WirelessIO extends Device {

    @Override
    public String getDevType(){
        return "WirelessIO";
    }

    public abstract void sendData(String dt);
    public abstract String recvData();

    public abstract void turnOFF();
    public abstract void turnON();
    public abstract String getName();
    public abstract State getState();
}
