package HWSystem.Devices;

import HWSystem.Protocols.Protocol;

public abstract class Device {
    protected State state;
    protected Protocol protocol;

    public abstract Protocol getProtocol();

    public abstract void turnOFF();
    public abstract void turnON();
    public abstract String getName();
    public abstract String getDevType();
    public abstract State getState();


}

