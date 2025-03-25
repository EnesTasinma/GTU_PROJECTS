package HWSystem.Devices;

import HWSystem.Protocols.Protocol;

public abstract class Device {
    protected State state;
    protected Protocol protocol;
    protected int DevID4Info;

    public void setDevID(int num4ID){
        DevID4Info = num4ID;
    }

    public int getDevID(){
        return DevID4Info;
    }

    public abstract Protocol getProtocol();

    public abstract void turnOFF();
    public abstract void turnON();
    public abstract String getName();
    public abstract String getDevType();
    public abstract State getState();


}

