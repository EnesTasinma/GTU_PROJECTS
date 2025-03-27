package HWSystem.Devices;

import HWSystem.Protocols.Protocol;

public abstract class Device {

    protected State state;
    protected Protocol protocol;

    protected int portID;
    protected int devID;

    public void setPortID(int pID) {
        this.portID = pID;
    }

    public void setDevID(int dID) {
        this.devID = dID;
    }

    public int getPortID() {
        return this.portID;
    }

    public int getDevID() {
        return this.devID;
    }

    public abstract Protocol getProtocol();

    public abstract void turnOFF();

    public abstract void turnON();

    public abstract String getName();

    public abstract String getDevType();

    public abstract State getState();

}
