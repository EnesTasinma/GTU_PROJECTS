package Data222_HW1.System.Devices;

public abstract class WirelessIO extends Devices {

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
